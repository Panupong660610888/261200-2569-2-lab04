public class Spell {

    private String name;
    private double mana;
    private int level;
    private double dmg;

    public String getName(){
        return name;
    }

    public double manaUsed() {
        return level*2;
    }

    public double getDamage(){
        return level * manaUsed();
    }

    public void levelUP(){
        level++;
    }

    Spell (String _name) {
        this.name = _name;
        this.mana = manaUsed();
        this.level = 1;
        this.dmg = getDamage();
    }

}
