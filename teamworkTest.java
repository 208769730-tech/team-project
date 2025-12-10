import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class teamworkTest {
static void main() {
    Scanner sc = new Scanner(System.in);
    List<person> allGirls = new ArrayList<>();
    //there are three girls'  information
    person Marry = new person("Marry", 22, "kind");
    person Anna = new person("Anna", 18, "outgoing");
    person lisa = new person("lisa", 19, "funny");
    allGirls.add(Marry);
    allGirls.add(Anna);
    allGirls.add(lisa);
    //Add the three girls' information to the database.


    System.out.println("Marry's message");
    System.out.println("Do you want to change Marry's message");
    String change = sc.next();
    if (change.equals("yes")) {
        addGirls(Marry);
        Marry.choice();
    } else {
        Marry.choice();
    }
    System.out.println("------------------------------------------");
    System.out.println("Anna's message");
    System.out.println("Do you want to change Anna's message");
    String change2 = sc.next();
    if (change2.equals("yes")) {
        addGirls(Anna);
        Anna.choice();
    } else {
        Anna.choice();
    }
    System.out.println("------------------------------------------");
    System.out.println("lisa's message");
    System.out.println("Do you want to change lisa's message");
    String change3 = sc.next();
    if (change3.equals("yes")) {
        addGirls(lisa);
        lisa.choice();
    } else {
        lisa.choice();
    }
    //This program is used to modify the personal information of the three girls.



    System.out.println("------------------------------------------");
    System.out.println("Do you want to add new girls? ");
    String add = sc.next();
    while (add.equals("yes")) {
        person newGirl = new person();
        addGirls(newGirl);
        System.out.println("------------------------------------------");
        newGirl.choice();
        System.out.println("Do you want to add new girls?");
        String continue1 = sc.next();
        allGirls.add(newGirl);
        if (!continue1.equals("yes")) {
            break;
        }
    }
    //Add information for the new girl



    System.out.println("------------------------------------------");
    System.out.println("You are the man who want to meet these girls. ");
    System.out.println("What's your name?");
    String name1 = sc.next();
    System.out.println("What's your age?");
    int age1 = sc.nextInt();
    System.out.println("What's your personality?");
    String personality1 = sc.next();
    System.out.println("who's your favourite girl?");
    String name2 = sc.next();
    //The user's personal information



    System.out.println("--------------------------------------------");


    System.out.println("which girl you want to search?");
    String target = sc.next();
    boolean found = false;
    for (person girl : allGirls) {
        int count = 0;
        boolean canMeet=false ;
        if (Objects.equals(target, girl.getName())) {
            found=true;

            if (Objects.equals(personality1, girl.getPersonality())) {
                count = count + 40;
                canMeet = true;
            }
            if (age1 == girl.getAge()) {
                count = count + 35;
                canMeet = true;
            }
            if (girl.getName().equals(name2)) {
                count=count+25;
                canMeet = true;
            }
            if (canMeet) {
                System.out.println(name1+",you can meet " + girl.getName());
            }

            System.out.println(  "your compatibility with" +girl.getName()+"is:" + count + "%");
            System.out.println("Hope you have a good date!");
            break;
            //it can calculate the compatibility
        }
    }

    if (!found) {
        System.out.println(name1+",I can't find the girl");
    }

}
//
public static void addGirls(person girl){
    Scanner sc = new Scanner(System.in);
    System.out.println("name: ");
    girl.setName(sc.next());
    System.out.println("age: ");
    girl.setAge(sc.nextInt());
    System.out.println("Personality: ");
    girl.setPersonality(sc.next());
//List the girls' information

    }


}
