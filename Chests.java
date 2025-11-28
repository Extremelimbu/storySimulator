import java.util.Random;            //random number generator class

/**
 * Chest class is inherited from its parent the Items class, where they share same fields/methods
 * Chest contains additional properties due it being fixed and requiring an 'open' functionality
 * @author (your name)
 * @version (a version number or a date)
 */
class Chests extends Items
{
   private boolean isOpened;       //state of the chests, true if already open and false if unopened
   private Random rand = new Random();      //access to the random class of methods
   //chests contain only 4 random items that give side effects: healing, monster juice, empowering, holy essence)
    /**
    * constructor method that initialises the fields 
    */  
   public Chests(String pName, boolean pIsHIdden, int pWeight){        //isLock = isHidden
        super(pName, pIsHIdden, pWeight);       //passes to its super method 
        super.isChest = true;           //it is a treasure chest   
        isOpened = false;    //all chests are assummed to be unopened at the start
        super.isPickable = false;
   }
    /**
    * set method that sets the current state of this chest
    */  
   public void setChestState(boolean state){        //true means opened already and false means unopened
        isOpened = state;       
   }

    /**
    * get method that returns that current state of the chest
    */  
   public boolean getChestState(){
       return isOpened;
   }
   
    /**
    * method that calculates a random effect and returns this to the player class in order to calculate what gets loaded in
    */  
   public String randomEffectsGenerator(){
        //determine what special effect gets returned from within each treasure chest when a user opens it
        int randNum = (rand.nextInt(3) + 1);    //generates a random number between 0-3 so add 1 to find a number between 1-4
        String effects = "";    //represents the side effects from opening a random chest
        
        switch(randNum){        //case by case check of each random number
            case(1):            
                effects = "Healing";       
            break;
            case(2):
                effects = "monster";
            break;
            case(3):
                effects = "empowering";
            break;
            case(4):
                effects = "holy";
            break;          
        }
        return effects;         //main program will calculate what special effects to apply on the player class object
   } 
}
