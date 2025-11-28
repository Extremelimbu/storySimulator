import java.util.HashMap;
import java.util.Arrays;
/**
 * Responsible for managing the Chest class with its own separate methods that handle loading and initialsing each new chest
 * @Extreme Limbu
 * @2.02
 */
public class chestManager
{   //responsible for loading special effects into each of the chests, resetting them and then passing the value of the weight onwards
    HashMap<Chests, String> chestList = new HashMap<>();        //chest is the key which stores the special effects as its string array column
    Chests[] chestNum = new Chests[13];     //creates an array of all 14 chests 
    disposableItems potions;    //declartion of the potions object
    
    /**
     * constructor method where the potions object is instantiated
     */
    public chestManager(){      
        potions = new disposableItems("Potions", false, 1);
    }
    
    /**
     * initalises the chest values when loaded
     */
    public void storeChests(Chests[] pChests){
        chestNum = pChests;         //initialises the passed in parameters
    }
}
