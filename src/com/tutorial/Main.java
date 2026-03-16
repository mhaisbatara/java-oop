package com.tutorial;

class Player{
    private String nama;
    private int baseHealt;
    private int baseAttack;
    private Armor armor;
    private Weapon weapon;
    private int level;
    private int incrementHealt;
    private int incrementAttack;



    public Player(String nama){
        this.nama = nama;
        this.baseHealt = 100;
        this.baseAttack = 100;
        this.level = 1;
        this.incrementHealt = 20;
        this.incrementAttack = 20;


    }

    public void display(){
        System.out.println("\nnama\t\t: " + this.nama);
        System.out.println("level\t\t: " + this.level);
        System.out.println("maxHealt\t: " + this.maxHealt());
        System.out.println("attack\t\t: " + this.getAttackPower());

    }

    public void levelUp(){
        level++;
    }

    public void setArmor(Armor armor){
        this.armor = armor;
    }

    public void setWeapon(Weapon weapon){
        this.weapon = weapon;

    }

    public int maxHealt(){
        return this.baseHealt +this.level * this.incrementHealt + this.armor.getaddHealt();
    }

    public int getAttackPower(){
        return this.baseAttack + this.level * this.incrementAttack + this.weapon.getAttack();
    }

}

class Weapon{
    public String nama;
    public int attack;

    public Weapon(String nama, int attack){
        this.nama = nama;
        this.attack = attack;
    }

    public int getAttack(){
        return this.attack;
    }

}


class Armor{
    private String nama;
    private int strength;
    private int healt;

    public Armor(String nama, int strength, int healt){
        this.nama = nama;
        this.strength = strength;
        this.healt = healt;

    }

    public int getaddHealt(){
        return this.strength * 10 + this.healt;

    }

    public int getStrength(){
        return this.strength;
    }

}

public class Main {
    public static void main(String[] args){

        Player player1 = new Player("hais");
        Armor armor1 = new Armor("baju besi",5,100);
        Weapon weapon1 = new Weapon("pedang", 10);
        player1.setArmor(armor1);
        player1.setWeapon(weapon1);


        player1.display();
        player1.levelUp();
        player1.display();

    }
}
