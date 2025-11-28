import java.util.ArrayList; // import the ArrayList class
import java.util.HashMap; // import the HashMap class
/**
 * Responsible for managing the item inventory, history of rooms visited, weighting, potion effects and health of the main player
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Player
{           //something is wrong with the indent on this page, using blueJ is messy
   private ArrayList<Items> userInventory = new ArrayList<Items>();
   private HashMap<String, ArrayList<Items>> roomUserInventory = new HashMap<String, ArrayList<Items>>() ;
   private RoomHistory room = new RoomHistory();        //reference to the class RoomHistory and its methods
   private ArrayList<Items> userItems = new ArrayList<Items>();         //collection of what the user has collected from here
   private ArrayList<disposableItems> potionInventory = new ArrayList<disposableItems>();      //separate tracker for the potions which are disposable items
   private int numPotions = 0;     //initialisation of the total number of potions at the start, as a tracker instead
   private int health;     //players health is 3
   private int weightLimit = 3;        //weight refers to the healing potions only
        
   /**
   * Constructor method that sets the value of the health attribute
   */
   public Player(){
        health = 3;
   }
   
   /**
   * Get method that returns the health attribute
   */
   public int getHealth(){
        return health;
   }
   /**
   * method that increments the health field by 1 and then returns it back to the Game class
   */
   public int addHealth(){
        health += 1;
        return health;
   }
   /**
   * setter method that stores the contents of the parameter into the userInventory field
   */
   public void setUserInventory(ArrayList<Items> pItemInventory){          //sets the overall user inventory at each new update of an instance
        userInventory = pItemInventory; 
   }

   /**
   * getter method that returns the userInventory field
   */
   public ArrayList<Items> getUserInventory(){
        return userInventory;    
   }
   /**
   * method that increments the number of potions by 1
   */
   public void addPotions(){
        numPotions = numPotions + 1;
   }   
    
   /**
   * method that generates the random effects caused whenever a potion is used
   */
   public String randomEffects(){
       int randomInt = (int) (Math.random() * 0) + 1;   //random number as a 1 or 2
       String specialType = "";     //instantiates the special type of effect
       if(randomInt == 1){      //if a 1 has been generated
          specialType = "Healing";  //the special type of effect is healing 
       }    
       else{
          //attack power up by 1 to be added later on
       }
       return specialType;      //return this special type
   }

   /**
   * get method that returns the number of potions
   */   
   public int getNumPotions(){
       return numPotions;
   }
   /**
   * method that returns whether or not a potion has been removed or not
   */
   public boolean removePotions(){
        if(numPotions <=0 ){        //if there are no more potions then return false
            return false;           //there are no more potions
        }
        numPotions -= 1;        //decrement the number of potions
        return true;        //1 potion has successfully been removed 
   }

   /**
   * set method that sets the value of the potion inventory
   */
   public void setPotionInventory(ArrayList<disposableItems> pPotionInventory){        //also responsible for proper format
        potionInventory = pPotionInventory;
   }

   /**
   * method that displays and outputs the number of potions in their correct format
   */
   public void outPotionInventory(){
        if(numPotions != 0){
            System.out.print(" Potions(x" + numPotions + ")");
            System.out.println("");
        }        
   }
    
   /**
   * get method that calculates the total weight of all the items so far and then returns it
   */
   public int getTotalWeight(){     //when 1 potion wants to be added to the inventory list      
        int totalWeight = 0;        //the total weight of the items in the inventory so far
        for(int i = 0; i <= userItems.size() - 1; i++){     //iterates through each item in the inventory list
            totalWeight = totalWeight + userItems.get(i).getWeight();       //adds the weight of each item to the running total
        }
        return totalWeight;     //returns this running total
   }
    
   /**
   * get method that returns the inventory of user items
   */
    public ArrayList<Items> getUserItems(){
        return userItems;    
   }
   
   /**
   * method that adds the passed item to the user inventory
   */
   public void addUserItem(Items pItem){
        userItems.add(pItem);
   }

   /**
   *  method that removes the passed item from the array list
   */
   public void removeUserItem(Items pItem){
        userItems.remove(pItem);
   }

   /**
   * method that checks whether or not an item has been found from the arraylist or not
   */
   public boolean checkItem(Items pItem){         //checks for an item from the inventory list 
        boolean found = false;      //flag which checks whether an item has been found yet or not from the item list
        for(int i = 0; i <= userInventory.size() - 1; i++){     //iterates through each element within the loop as a search
            if(userInventory.get(i) == pItem){          //if the item is found then return the flag as being true
                found = true;           
            }
        }
        return found;       //returns the flag back to the main program
   }
}
