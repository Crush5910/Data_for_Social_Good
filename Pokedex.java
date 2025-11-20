import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Pokedex {

  private String[] name; //holds the names of pokemon
  private int[] dexNum; //holds their dex numbers
  private String[] type1; //hold their first typing
  private String[] type2; //hold their second typing
  private String[] generation; //hold their home generation

  Scanner input = new Scanner(System.in);//sets up the scanner


  //prints the initial question
  /* 
  user chooses between:
    1. Identify a Pokemon based on Pokedex number.
    2. Print all pokemon of a specified generation.
    3. Print all information for a specified Pokemon.
    4. Print all pokemon of a specified type.
  */
   public void print(){
    System.out.print("What would you like to do?\n1. Identify\n2. Look at a Generation\n3. Print All Info\n4. Print All of a Type\n");   
    int response = input.nextInt();

    //chooses what method to play depending on the input of the user.
    if(response == 1){ 
      System.out.print("\nPlease enter the Pokedex Number (1-1025): ");
      int num = input.nextInt(); //puts the user's input into a variable
      identify(num); //finds the Pokemon based on the Pokedex Number

      //asks if the user wants to print all info for pokemon
      System.out.print("Do you want to look at all of the Pokemon's info?");
      String answer = input.next();
      if(answer.equals("yes") || answer.equals("Yes")){ 
        printAllInfo(name[num-1]);
      } else {
        System.out.print("Goodbye");
      }
      
    } else if (response == 2){
       System.out.print("What generation? (write the word, Capital)" );
       String gen = input.next(); //puts the user's input into a varibale
       printWholeGen(gen); //prints all pokemon in the specified generation.
      
    } else if (response == 3){
      System.out.print("What Pokemon do you want to search up? (Capital)\n");
      String named = input.next();
      printAllInfo(named); //prints all information for a specified pokemon.
      
    } else if (response == 4){
      System.out.print("What Type are you looking for? (Capital): \n");
      String type = input.next();
      printAllOfType(type);
    }
  }

 /*
  * print all pokemon of a specified typing. 
  * Includes Pokedex number
  *
  */
  public void printAllOfType(String type){

    int count = 0; //meant to count how many Pokemon have the specified type. (count is off)
    for(int i = 0; i < 1025; i++){
      if(type1[i].equals(type) || type2[i].equals(type)){ //checks the fist type
        System.out.println(name[i] + ": " + type1[i] + ", " + type2[i] + "\n");
        count++;
      } 
    }
    //prints out how many pokemon of that type there are.
    System.out.print("\nThere are " + count + " Pokemon that are " + type + " Type.");
  }
  
 /*
  * prints every pokemon of the specified generation.
  * Includes Pokedex Number
  *
  */
  public void printWholeGen(String gen){

    int count = 0; //meant to count how many Pokemon are in the specified gen.
    for(int i = 0; i < 1025; i++){
      if(generation[i].equals(gen)){
        System.out.println(dexNum[i] + ". " + name[i] + "\n");
        count++;
      }
    }
    System.out.print("there are " + count + " Pokemon in Generation " + gen);
  }
  
 /*
  * prints the pokemon that corresponds to the taken pokedex number.
  * 
  */
  public void identify(int num){
    for(int i = 0; i < 1025; i++){
      if(dexNum[i] == num){ //looks through dexNum and finds the number that matches the taken Pokdex Number.
        System.out.println(name[i]);
      }
    }
  }
  
 /*
  * prints all the info available for a songle pokemon
  * is based on the name of the pokemon
  */
  public void printAllInfo(String named){

    //finds and prints the info
    for(int i = 0; i < 1025; i++){
      if(name[i].equals(named)){
        System.out.println(dexNum[i] + ". " 
                           + name[i] + ": " 
                           + type1[i] + ", " 
                           + type2[i] + ". Gen " 
                           + generation[i]);
      }
    }  
  }
  
  //sets the names of the pokemon to the file
  public void setName(String filename) throws IOException{

    File file = new File(filename); //accesses the file
    Scanner scanner = new Scanner(file); //reads through the file
    name = new String[1025]; 
    for(int i=0; i < 1025; i++){
      name[i]= scanner.nextLine(); 
      //sets each index to be the same as the text file
    }
    scanner.close();
  }

  //sets the Dex Number of the pokemon to the file
  public void setDexNum(String filename) throws IOException{
    
    File file = new File(filename);
    Scanner scanner = new Scanner(file);
    dexNum = new int[1025];
    for(int i=0; i < 1025; i++){
      dexNum[i]= scanner.nextInt();
    }
    scanner.close();

  }
  
  //sets the First Type of the pokemon to the file
  public void setTypeOne(String filename) throws IOException{
    
    File file = new File(filename);
    Scanner scanner = new Scanner(file);
    type1 = new String[1025];
    for(int i=0; i < 1025; i++){
      type1[i]= scanner.nextLine();
    }
    scanner.close();
  }

  //sets the Second Type of the pokemon to the file  
  public void setTypeTwo(String filename) throws IOException{
    
    File file = new File(filename);
    Scanner scanner = new Scanner(file);
    type2 = new String[1025];
    for(int i=0; i < 1025; i++){
      type2[i]= scanner.nextLine();
    }
    scanner.close();
  }

  //sets the generatin of the pokemon to the file
  public void setGeneration(String filename) throws IOException{
    
    File file = new File(filename);
    Scanner scanner = new Scanner(file);
    generation = new String[1025];
    for(int i=0; i < 1025; i++){
      generation[i]= scanner.nextLine();
    }
    scanner.close();
  }
   


}
