interface Accessories {
    String getName();
    void showAllStat(); //polymorph
    void levelUP();
}

interface Weapon extends Accessories {
    double weightCal(); //polymorph
}

interface AtkWeapon extends Weapon {
    double dmgCal(); //polymorph
}

interface DefenseWeapon extends Weapon { //polymorph
    double defCal();//polymorph
}

interface Shield extends DefenseWeapon {
    String getShieldSize();
}

class Sword implements AtkWeapon{

    private String name;
    private int level;
    private double dmg;

    public double dmgCal() {
        return level*5;
    }

    public double weightCal() {
        return level*1.5;
    }

    public String getName() {
        return name;
    }

    public void showAllStat() {
        IO.println("Damage: " + dmgCal());
        IO.println("Weight " + weightCal());
    }

    public void levelUP() {
        level++;
        dmgCal();
        weightCal();
    }

    Sword (String _name){
        name = _name;
        level = 1;
    }
}

class Bow implements AtkWeapon{

    String name;
    int level;

    public double dmgCal() {
        return level*3;
    }

    public double weightCal() {
        return level;
    }

    public String getName() {
        return name;
    }

    public void showAllStat() {
        IO.println("Atk: " + dmgCal());
        IO.println("Weight " + weightCal());
    }

    public void levelUP() {
        level++;
        dmgCal();
        weightCal();
    }

    Bow(String _name){
        name = _name;
        level = 1;
    }

}

class Staff implements AtkWeapon {

    String name;
    int level;

    public double dmgCal() {
        return level*2;
    }

    public double weightCal() {
        return level*1.2;
    }

    public String getName() {
        return name;
    }

    public void showAllStat() {
        IO.println("Sp.Atk: " + dmgCal());
        IO.println("Weight " + weightCal());
    }

    public void levelUP() {
        level++;
        dmgCal();
        weightCal();
    }

    Staff(String _name) {
        name = _name;
        level = 1;
    }

}

class ArmShield implements Shield {

    public String getShieldSize() {
        return "Small";
    }

    String name;
    int level;

    public double defCal() {
        return level*2.2;
    }

    public double weightCal() {
        return level*1.2;
    }

    public String getName() {
        return name;
    }

    public void showAllStat() {
        IO.println("Def: " + defCal());
        IO.println("Weight " + weightCal());
    }

    public void levelUP() {
        level++;
        defCal();
        weightCal();
    }

    ArmShield (String _name){
        name = _name;
        level = 1;
    }
}

class LargeShield implements Shield {

    String name;
    int level;
    double dmg;


    public String getShieldSize() {
        return "Large";
    }

    public double defCal() {
        return level*3;
    }

    public double weightCal() {
        return level*2;
    }

    public String getName() {
        return name;
    }

    public void showAllStat() {
        IO.println("Def: " + defCal());
        IO.println("Weight " + weightCal());
    }

    public void levelUP() {
        level++;
        defCal();
        weightCal();
    }

    LargeShield(String _name){
        name = _name;
        level = 1;
    }

}

