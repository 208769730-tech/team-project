public class person {
    private String name;
    private int age;
    private String personality;
    //Private member  variables



    public person(String name, int age, String personality) {
        this.name = name;
        this.age = age;
        this.personality = personality;
    }
    // Parameterized constructor: Initialize object with passed name, age, personality

    // Setter methods:name,age,personality
    public void setName(String name) {

            this.name = name;

    }


    public void setAge(int age) {

            this.age = age;
    }

    public void setPersonality(String personality) {

            this.personality = personality;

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

