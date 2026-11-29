import java.util.Scanner;
public class game{
    static String name;
    static int herohealth;
    static int heromaxhealth;
    static int herolevel=1;
    static int heroexp=0;
    static int heroattack;
    static int gold=0;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("+++WELCOME TO RPG GAME+++");
        System.out.println("THERE IS A LEGENDARY TREASURE WAITING FOR YOU..");
        System.out.println();
        // take the hero's name
        System.out.println("Enter your Hero's name: ");
        name = input.nextLine();
        String heroClass;
        //to handle invalid class
        while (true) {
            System.out.println("choose the Hero Class (Warrior , Rogue , Mage , Barbarian)");
            heroClass = input.nextLine();
            if (heroClass.equalsIgnoreCase("warrior")
                    || heroClass.equalsIgnoreCase("rogue")
                    || heroClass.equalsIgnoreCase("mage")
            || heroClass.equalsIgnoreCase("barbarian")){ break;}
            System.out.println("Invalid class! \n Please try again."); }
        // creat the hero
        creathero(name,heroClass);
        // disply stats
        displystats();
        boolean gamerunning = true;
        // the game loop
        while (gamerunning){
            boolean valid = true;
            // loop for options and handle invalid options
           while (valid){
               System.out.println("1.Explore");
               System.out.println("2.View Stats");
               System.out.println("3.Shop");
               System.out.println("4.Exit");
            System.out.println("Choose an option: ");
            int choice = readInt(input);
            switch (choice){
                case 1:
                    String res = explore();
                    if (res.equalsIgnoreCase("artifact")){
                        checkVictory();
                        gold+=100;
                        System.out.println("YOU GOT 100 GOLD!!");
                        valid=false;
                        gamerunning=false;
                    }
                    else if(res.equalsIgnoreCase("monster")) {
                        //arrays for monsters names,healths,attacks
                        String [] monsters={"Goblin" , "Troll", "Hydra"};
                        int [] monstersHealths= {50,70,90};
                        int [] monstersAttacks = {10,15,20};
                        // random monster appears
                        int monsterIndex = (int) (Math.random()*3);
                        int [] battelRes= battle(herohealth,heroattack,monsters[monsterIndex],monstersHealths[monsterIndex],monstersAttacks[monsterIndex]);
                        // update hero health after battle
                        herohealth = battelRes[0];
                        int expGained = battelRes[1];
                        if (checkGameOver()){
                            valid=false;
                            gamerunning=false;
                            break;
                        }
                        // add experience
                        if (expGained>0){
                            heroexp+=expGained;
                            // check level up
                            int[] levelup = checkuplevel(herolevel,heromaxhealth,heroexp,herohealth,heroattack);
                            // change values
                            herolevel = levelup[0];
                            heromaxhealth = levelup[1];
                            heroexp = levelup[2];
                            herohealth = levelup[3];
                            heroattack = levelup[4];
                        }
                    }break;
                case 2:
                    displystats();
                    valid=false;
                    break;
                case 3:
                    boolean shop=true;
                    //loop for shop option and it handle invalid options
                    while (shop) {
                        System.out.println("===============");
                        System.out.println("===RPG SHOP===");
                        System.out.println("===============");
                        System.out.println("You Have " + gold + " Gold!");
                        System.out.println("----SHOP LIST----");
                        System.out.println("1.50 HP for 80 gold  \n2.100 HP for 120 gold \n3.120 HP for 150 gold \n4.50 EXP for 200 gold \n5.Exit");
                        System.out.println("Choose an option: ");
                        int choice2 = readInt(input);
                        switch (choice2) {
                            case 1:
                                if (gold >= 80) {
                                    herohealth += 50;
                                    gold-=80;
                                    System.out.println("Now you have "+herohealth+" HP!");
                                    System.out.println("You have "+gold+" gold..");
                                    shop = false;
                                } else {
                                    System.out.println("Your Gold Is Not Enough");
                                    shop = false;
                                }
                                break;
                            case 2:
                                if (gold >= 120) {
                                    herohealth += 100;
                                    gold-=120;
                                    System.out.println("Now you have "+herohealth+" HP!");
                                    System.out.println("You have "+gold+" gold..");
                                    shop = false;

                                } else {
                                    System.out.println("Your Gold Is Not Enough");
                                    shop = false;
                                }
                                break;
                            case 3:
                                if (gold >= 150) {
                                    herohealth += 120;
                                    gold-=150;
                                    System.out.println("Now you have "+herohealth+" HP!");
                                    System.out.println("You have "+gold+" gold..");
                                    shop = false;

                                } else {
                                    System.out.println("Your Gold Is Not Enough");
                                    shop = false;
                                }
                                break;
                            case 4:
                                if (gold>=200){
                                    heroexp+=50;
                                    gold-=200;
                                    System.out.println("Now you have "+heroexp+" EXP!");
                                    System.out.println("You have "+gold+" gold..");
                                    shop = false;
                                } else {
                                    System.out.println("Your Gold Is Not Enough");
                                    shop = false;
                                }
                                break;
                                case 5:
                                 shop=false;
                                 System.out.println("Exiting the shop...");
                                    break;
                            default:
                                System.out.println("Invalid option!");
                        }
                        valid=false;
                    }                        break;
                case 4:
                    System.out.println("Thanks for playing! \nSee you soon..");
                    gamerunning=false;
                    valid=false;
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }}
    }
    // read an int safely, returns -1 if the input is not a number
    public static int readInt(Scanner input){
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    // creat the hero based on the chosen class
    public static void creathero( String name ,String heroClass){
        if (heroClass.equalsIgnoreCase ("warrior")){
            heromaxhealth=120;
            herohealth=120;
            heroattack=40;
        } else if (heroClass.equalsIgnoreCase("rogue")) {
            heromaxhealth=100;
            herohealth=100;
            heroattack=25;
        }
        else if (heroClass.equalsIgnoreCase("mage")){
            heromaxhealth=90;
            herohealth=90;
            heroattack=20;}
        else if (heroClass.equalsIgnoreCase("barbarian")) {
            heromaxhealth=110;
            herohealth=110;
            heroattack=30;

        }
        System.out.println("Welcome "+name +" The mighty "+heroClass +"!");}
    // disply the stats
    public static void displystats(){
        System.out.println("====================");
        System.out.println("Hero: "+name);
        System.out.println("level: "+ herolevel);
        System.out.println("HP: "+ herohealth +"/"+heromaxhealth);
        System.out.println("Attack: "+heroattack);
        System.out.println("EXP: "+heroexp);
        System.out.println("Gold: "+gold);
        System.out.println("====================");}
    //this method returns random monster or artifact
    public static String explore(){
        int event=(int)(Math.random()*4);
        if (event == 0){
            System.out.println("\nyou entered the dark forest...");
            System.out.println("A wild Goblin appears!");
            return "monster";
        } else if (event == 1) {
            System.out.println("\nyou venture into the mountains...");
            System.out.println("The Troll appears!");
            return "monster";
        } else if (event == 2) {
            System.out.println("\n you approach the swamp...");
            System.out.println("The Hydra appears!");
            return "monster";
        }
        else {
            System.out.println("\nyou explore deeper...");
            System.out.println("YOU FOUND THE LEGENDARY ARTIFACT!!");
            return "artifact";}
    }
    // calculate the damage
    public static int calculatedamage(int attack){
        int chance= (int)(Math.random()*100)+1;
        // 20% it can be a critical hit
        boolean criticalhit = chance<=20;
        int basedamage= (int)(attack*(0.8+(Math.random()*0.4)));
        int finaldamage;
        if (criticalhit){
            finaldamage= basedamage*2;
            gold+=20;
            System.out.println("------CRITICAL HIT------");
            System.out.println("YOU HAVE GOT 20 GOLD!!");
        }
        else {finaldamage=basedamage;}
        return finaldamage;
    }
    // the battle method
    public static int[] battle( int herohealth , int heroattack , String monstername , int monsterhealth , int monsterattack){
        int expgained=0;
        int currentHeroHealth = herohealth;
        int currentMonsterHealth = monsterhealth;
        System.out.println("\n....BATTLE STARTS IN...1 2 3");
        while (currentHeroHealth>0 && currentMonsterHealth>0) {
            int herodamage = calculatedamage(heroattack);
            currentMonsterHealth=(currentMonsterHealth-herodamage);
            System.out.println("You Attacks " + monstername + " for " + herodamage + " damage!");
            if (currentMonsterHealth<=0) {
                System.out.println(name +" defeated the " +monstername+"!");
                expgained+=50;
                gold+=50;
                System.out.println("YOU WON THE BATTLE AND YOU GOT 50 GOLD AND 50 EXP!!");
                break;
            }
            int monsterdamage = calculatedamage(monsterattack);
            currentHeroHealth=(currentHeroHealth-monsterdamage);
            System.out.println(monstername + " Attacks you for " + monsterdamage + " damage!");
            if (currentHeroHealth<=0){
                System.out.println("you have been defeated by "+monstername+"....");

                break;
            }
            System.out.println("-----------------------------");
            System.out.println("your HP: "+currentHeroHealth+" | "+monstername+" HP: "+currentMonsterHealth);
            System.out.println("-----------------------------");
        }
        int[] results= {currentHeroHealth,expgained,gold};
        return results;}
    public static int[] checkuplevel(int currentlevel, int maxhealth ,int currentexp, int currenthealth, int currentattack){
        int EXPneeded= currentlevel*100;
        if (currentexp>=EXPneeded){
            currentexp-=EXPneeded;
            //level up
            currentlevel++;
            currentattack+=20;
            currenthealth=maxhealth;
            maxhealth+=20;
            System.out.println("********************");
            System.out.println("     LEVEL UP!!!    ");
            System.out.println("********************");
            System.out.println("You are now level: "+ currentlevel);
            System.out.println("Your health now: "+currenthealth);
            System.out.println("Max health increased to: "+maxhealth);
            System.out.println("Attack increased to: "+currentattack);
            //check if exp more than expneeded for one level
            if(currentexp>= currentlevel*100){
                return checkuplevel(currentlevel,maxhealth,currentexp,currenthealth,currentattack);}}
        int[]newstats={currentlevel,maxhealth,currentexp,currenthealth,currentattack};
        return newstats;}
    public static boolean checkGameOver(){
        if (herohealth <= 0){
            System.out.println("\n GAME OVER!");
            return true;
        }
        return false;
    }
    public static void checkVictory(){
        System.out.println("\n  CONGRATULATIONS!!!");
        System.out.println("You found the legendary Artifact and won the game!");
    }
}
