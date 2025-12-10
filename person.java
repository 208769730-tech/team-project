public class person {
    private String name;
    private int age;
    private String personality;
    //Private member  variables

    public person() {
        this.name = "unknown";
        this.age = 0;
        this.personality = "unknown";
        }
    //No-argument constructor: Initialize object with default values when no parameters are passed

    public person(String name, int age, String personality) {
        this.name = name;
        this.age = age;
        this.personality = personality;
    }
    // Parameterized constructor: Initialize object with passed name, age, personality

// Setter methods:name,age,personality
    public void setName(String name) {
        if(name.length()>10){
            System.out.println("the name is too long");
            this.name = "unknown";
        }
        else{
            this.name = name;
        }
    }


    public void setAge(int age) {
        if(age<18||age>100){
            System.out.println("the age is not valid");
            this.age = 0;
        }
        else{
        this.age = age;}
    }

    public void setPersonality(String personality) {
        if(personality.length()>20){
            System.out.println("the personality is too long");
            this.personality = "unknown";
        }
        else {
            this.personality = personality;
        }
    }



//Getter methods:name,age,personality
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPersonality() {
        return personality;
    }


// Display method:Display the customer's information
    public void choice(){
        System.out.println("her name:"+ getName());
        System.out.println("her age:"+ getAge());
        System.out.println("her personality:"+ getPersonality());
    }
}

