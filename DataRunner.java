import java.io.IOException;

public class DataRunner {
  public static void main(String[] args)throws IOException{
    
    Pokedex dex = new Pokedex();

    //sets the variables to the txt files
    dex.setName("Names.txt");
    dex.setDexNum("DexNumber.txt");
    dex.setTypeOne("TypeOne.txt");
    dex.setTypeTwo("TypeTwo.txt");
    dex.setGeneration("Generation.txt");

    dex.print(); // plays the program
  
  }
}