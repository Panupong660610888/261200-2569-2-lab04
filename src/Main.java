void main() {

    Swordman kirito = new Swordman("Kirito");
    Swordman shanks = new Swordman("Shanks");

    Sword excalibur = new Sword("excalibur");
    Sword katana = new Sword("Katana");

    ArmShield dragon = new ArmShield("Dragon Shield");
    LargeShield paladin = new LargeShield("Paladin Shield");

// --------------------------------------------------------------------------

    Mage harry = new Mage("Harry Potter");
    Staff stick = new Staff("Stick Staff");

    Spell thunder = new Spell("Thunder Bolt");

//---------------------------------------------------------------------------

    Archer robin = new Archer("Robin Hood");
    Bow rama = new Bow ("Rama's Bow");


    //-----------------------------------------------------------------------


    //equip

    shanks.showAllStat();
    shanks.equip(katana);

    robin.showAllStat();
    robin.equip(rama);

    //attack

    shanks.attack(robin);
    robin.showAllStat();

    robin.attack(shanks);
    shanks.showAllStat();

    robin.charge(4);
    robin.attack(shanks);
    shanks.showAllStat();

    harry.equip(stick);
    harry.charge(4);
    harry.castSpell(thunder,shanks);
    shanks.showAllStat();
}







