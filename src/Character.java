interface Character {
    String getName();//polymorph
    void getAttacked(double dmg);
    void equip (Accessories acc); //polymorph
    void unequip (Accessories acc); //polymorph
    void showAllStat();
    void levelUP();
    double updateBaseSpd();
    double updateMaxHP();
    void spdCal(Accessories acc);
}

interface Melee extends Character {
    void defCal(DefenseWeapon acc);
    void useShield (DefenseWeapon acc); //polymorph
}

interface Range extends Character {
    void charge (double time_sec); //polymorph
}

interface Physical extends Character {
    void attack (Character enemy);
    void atkCal (AtkWeapon acc);
}

interface Magic extends Character {
    void castSpell (Spell spell, Character enemy);
    double updateMaxMana ();
    void sp_atkCal (AtkWeapon acc);
}

class Swordman implements Melee,Physical {

    public String name;
    public int level;
    private double hp;
    private double atk;
    private double def;
    private double baseSpd;
    private boolean swordEquip;
    private boolean shieldEquip;
    private double spd;

    public void useShield(DefenseWeapon acc) {
        if (acc instanceof ArmShield) {
            equip(acc);
            IO.println(" equip " + acc.getName() + " complete.");
            defCal(acc);
        } else {
            IO.println("Can equip shield only.");
            IO.println();
        }
    }

    public void attack(Character enemy) {
        enemy.getAttacked(atk);
    }

    public void atkCal(AtkWeapon acc) {
        if (acc instanceof Sword) {
            if (swordEquip) {
                atk = atk + ((Sword) acc).dmgCal();
            }
            if (!swordEquip) {
                atk = atk - ((Sword) acc).dmgCal();
            }
        }
    }

    public String getName() {return name;}

    public void getAttacked(double dmg) {
        hp = (hp + def) - dmg;

        IO.println(this.name + " is attacked by " + dmg);
        IO.println(this.name + " get " + dmg + " damages.");
        IO.println();
    }

    public void equip(Accessories acc) {
        if (acc instanceof Sword) {
            if (swordEquip) {
                IO.println("you can't equip this sword, you have sword in slot. ");
                IO.println();
            }
            if (!swordEquip) {
                swordEquip = true;
                atkCal(((Sword) acc));

                IO.println(this.name + " equip " + ((Sword) acc).getName());
                IO.println();
            }
        }else{
            IO.println("Can equip sword only.");
            IO.println();
        }
    }

    public void unequip(Accessories acc) {
        if (acc instanceof Sword) {
            if (!swordEquip) {
                IO.println("you dont have this sword, you can't unequip.");
                IO.println();
            }
            if (swordEquip) {
                swordEquip = false;
                atkCal(((Sword) acc));

                IO.println(this.name + " unequip " + ((Sword) acc).getName());
                IO.println();
            }
        }
        if (acc instanceof ArmShield) {
            if (!shieldEquip) {
                IO.println("you can't unequip.");
                IO.println();
            }
            if (shieldEquip) {
                shieldEquip = false;
                defCal(((ArmShield) acc));
                IO.println(this.name + " unequip " + ((ArmShield) acc).getName());
                IO.println();
            }
        }
    }

    public void showAllStat() {
        IO.println("Name: "+ name);
        IO.println("Character Level: " + level);
        IO.println("HP: " + hp + "/" + updateMaxHP());
        IO.println("Speed: " + spd );
        IO.println("Atk: " + atk);
        IO.println("Def: " + def);
        IO.println();
    }

    public void levelUP() {
        level++;
        hp = updateMaxHP();
        baseSpd = updateBaseSpd();
        spd = baseSpd;

        IO.println(this.name + " level up to level " + this.level);
        IO.println();
    }

    public double updateBaseSpd() {return 100 + 2 * level;}

    public double updateMaxHP() {return 100 + 10 * level;}

    public void defCal(DefenseWeapon acc) {
        if (acc instanceof ArmShield) {
            if (shieldEquip) {
                def = def + ((ArmShield) acc).defCal();
            }
            if (!shieldEquip) {
                def = def - ((ArmShield) acc).defCal();
            }
        }
    }

    public void spdCal(Accessories acc) {
        if (acc instanceof Sword){
            if (swordEquip){
                spd = spd - ((Sword) acc).weightCal();
            }else{
                spd = spd + ((Sword) acc).weightCal();
            }
        }if (acc instanceof ArmShield){
            if (shieldEquip){
                spd = spd - ((ArmShield) acc).weightCal();
            }else{
                spd = spd + ((ArmShield) acc).weightCal();
            }
        }

    }

    Swordman (String _name) {
        this.name = _name;
        this.level = 1;
        this.hp = updateMaxHP();
        this.def = 0;
        this.atk = 5;
        this.swordEquip = false;
        this.shieldEquip = false;
        this.baseSpd = 100.0;
        this.spd = baseSpd;
    }

}

class Mage implements Range, Magic {

    public String name;
    public int level;
    private double hp;
    private double sp_atk;
    private double mana;
    private double def;
    private double baseSpd;
    private double spd;
    private boolean isCharge;
    private boolean staffEquip;

    public void castSpell(Spell spell, Character enemy) {
        if (spell.manaUsed() <= mana) {
            enemy.getAttacked(spell.getDamage() + sp_atk);
            if (isCharge) {
                isCharge = false;
                sp_atk /= 2;
            }
        } else {
            IO.println("mana don't enough for use this skill");
            IO.println();
        }
    }

    public double updateMaxMana() {
        return 100 + 2 * level;
    }

    public void sp_atkCal(AtkWeapon acc) {
        if (acc instanceof Staff) {
            if (staffEquip) {
                sp_atk = sp_atk + ((Staff) acc).dmgCal();
            } else {
                sp_atk = sp_atk - ((Staff) acc).dmgCal();
            }
        }
    }

    public void charge(double time_sec) {
        if (time_sec >= 5) {
            sp_atk = sp_atk * 2;
            isCharge = true;
        } else {
            IO.println("Charge canceled");
            IO.println();
        }
    }

    public String getName() {
        return name;
    }

    public void getAttacked(double dmg) {
        hp = (hp + def) - dmg;

        IO.println(this.name + " is attacked by " + dmg);
        IO.println(this.name + " get " + dmg + " damages.");
        IO.println();
    }

    public void equip(Accessories acc) {
        if (acc instanceof Staff) {
            if (staffEquip) {
                IO.println("you can't equip this staff, you have staff in slot. ");
                IO.println();
            }
            if (!staffEquip) {
                staffEquip = true;
                sp_atkCal(((Staff) acc));

                IO.println(this.name + " equip " + ((Staff) acc).getName());
                IO.println();
            }
        }else{
            IO.println("Can equip staff only.");
            IO.println();
        }
    }

    public void unequip(Accessories acc) {
        if (acc instanceof Staff) {
            if (!staffEquip) {
                IO.println("you dont have this staff, you can't unequip.");
                IO.println();
            }
            if (staffEquip) {
                staffEquip = false;
                sp_atkCal(((Staff) acc));

                IO.println(this.name + " unequip " + ((Staff) acc).getName());
                IO.println();
            }
        }
    }

    public void showAllStat() {
        IO.println("Name: " + name);
        IO.println("Character Level: " + level);
        IO.println("HP: " + hp + "/" + updateMaxHP());
        IO.println("Speed: " + spd);
        IO.println("Mana: " + mana + "/" + updateMaxMana());
        IO.println("Sp.Atk: " + sp_atk);
        IO.println("Def: " + def);
        IO.println();

    }

    public void levelUP() {
        level++;
        hp = updateMaxHP();
        mana = updateMaxMana();
        baseSpd = updateBaseSpd();
        spd = baseSpd;
    }

    public double updateBaseSpd() {
        return 100 + 1.2 * level;
    }

    public double updateMaxHP() {
        return 100 + 5 * level;
    }

    public void spdCal(Accessories acc) {
        if (acc instanceof Staff) {
            if (staffEquip) {
                spd = spd - ((Staff) acc).weightCal();
            } else {
                spd = spd + ((Staff) acc).weightCal();
            }
        }
    }
    Mage (String _name) {
        this.name = _name;
        this.level = 1;
        this.hp = updateMaxHP();
        this.mana = updateMaxMana();
        this.def = 0;
        this.sp_atk = 5;
        this.staffEquip = false;
        this.baseSpd = 100.0;
        this.spd = baseSpd;
        this.isCharge = false;
    }
}

class Archer implements Range,Physical {

    public String name;
    public int level;
    private double hp;
    private double atk;
    private double def;
    private double baseSpd;
    private boolean bowEquip;
    private double spd;
    private boolean isCharge;

    public void attack(Character enemy) {
        enemy.getAttacked(atk);
        if (isCharge) {
            isCharge = false;
            atk = atk/1.5;
        }
    }

    public void atkCal(AtkWeapon acc) {
        if (acc instanceof Bow) {
            if (bowEquip) {
                atk = atk + ((Bow) acc).dmgCal();
            }
            if (!bowEquip) {
                atk = atk - ((Bow) acc).dmgCal();
            }
        }
    }

    public void charge(double time_sec) {
        if (time_sec >= 3) {
            atk = atk * 1.5;
            isCharge = true;
        } else {
            IO.println("Charge canceled");
            IO.println();
        }
    }

    public String getName() {
        return name;
    }

    public void getAttacked(double dmg) {
        hp = (hp + def) - dmg;

        IO.println(this.name + " is attacked by " + dmg);
        IO.println(this.name + " get " + dmg + " damages.");
        IO.println();
    }

    public void equip(Accessories acc) {
        if (acc instanceof Bow) {
            if (bowEquip) {
                IO.println("you can't equip this bow, you have bow in slot. ");
                IO.println();
            }
            if (!bowEquip) {
                bowEquip = true;
                atkCal(((Bow) acc));

                IO.println(this.name + " equip " + ((Bow) acc).getName());
                IO.println();
            }
        } else {
            IO.println("Can equip bow only.");
            IO.println();
        }
    }

    public void unequip(Accessories acc) {
        if (acc instanceof Bow) {
            if (!bowEquip) {
                IO.println("you dont have this bow, you can't unequip.");
                IO.println();
            }
            if (bowEquip) {
                bowEquip = false;
                atkCal(((Bow) acc));

                IO.println(this.name + " unequip " + ((Bow) acc).getName());
                IO.println();
            }
        }
    }

    public void showAllStat() {
        IO.println("Name: " + name);
        IO.println("Character Level: " + level);
        IO.println("HP: " + hp + "/" + updateMaxHP());
        IO.println("Speed: " + spd);
        IO.println("Atk: " + atk);
        IO.println("Def: " + def);
        IO.println();
    }

    public void levelUP() {
        level++;
        hp = updateMaxHP();
        baseSpd = updateBaseSpd();
        spd = baseSpd;
    }

    public double updateBaseSpd() {return 100 + 10 * level;}

    public double updateMaxHP() {return 100 + 5 * level;}

    public void spdCal(Accessories acc) {
        if (acc instanceof Bow) {
            if (bowEquip) {
                spd = spd - ((Bow) acc).weightCal();
            } else {
                spd = spd + ((Bow) acc).weightCal();
            }

        }
    }
    Archer (String _name) {
        this.name = _name;
        this.level = 1;
        this.hp = updateMaxHP();
        this.def = 0;
        this.atk = 5;
        this.bowEquip = false;
        this.baseSpd = 100.0;
        this.spd = baseSpd;
    }
}
