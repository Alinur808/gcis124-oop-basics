
public class Pet {
    //class level variable, that are also called Fields or attributes
    private String name; // declaring Petname;
    private int age; // decalring pet age;
   
    public Pet(String petName, int petAge){
        this.name = petName; 
        this.age = petAge;

    }
    public void petActions(){
        System.out.println("My pet " + name + " walks and talks and its age is "+ age);
    }

    public static void main(String args[]){        

        Pet cat= new Pet("Tom", 3);  // Pet() is a constructor calling;
        cat.petActions();

    }
    
}


//removing static keyword from petActions forces us to instantiate the class
        //instantiation means creating an instance of a class
        //we create the instance/object of the Pet class as below
        //new is a keyword
        //Pet() is default constructor that is hidden
        //You use default constructor to create an object 
        //Using the instance name, call the (non-static) functions of the class


         //rules for constructor
    //1- accessibility is public
    //2- No return type, even no void
    //3- name of constructor should be matching name of the class
    //4- in java, no self in input parameters