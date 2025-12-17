
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

// 公共类名与文件名一致（假设文件名为Main.java）
public class teamworkTest3 {
    // ANSI转义码：定义彩色常量（适用于大多数终端，如Windows Terminal、Linux/macOS终端）
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";

    // 标准的main方法入口
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Person> allGirls = new ArrayList<>();
        // 初始化三个女孩信息（变量名小驼峰，符合规范）
        Person marry = new Person("Marry", 22, "kind");
        Person anna = new Person("Anna", 18, "outgoing");
        Person lisa = new Person("lisa", 19, "funny");
        allGirls.add(marry);
        allGirls.add(anna);
        allGirls.add(lisa);

        // 显示**彩色**功能目录
        System.out.println(ANSI_PURPLE + "=======Function Directory=======" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "1. View and modify girl's information" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "2. Add new girl's information" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + "3. Enter personal information and match with a girl" + ANSI_RESET);
        System.out.println(ANSI_PURPLE + "======================" + ANSI_RESET);
        System.out.print(ANSI_CYAN + "Please select a function (enter number 1-3):" + ANSI_RESET);
        int choice = sc.nextInt();
        sc.nextLine(); // 吸收换行符

        switch (choice) {
            case 1:
                // 处理已有女孩信息修改
                handleExistingGirls(allGirls, sc);
                break;
            case 2:
                // 处理添加新女孩
                handleAddNewGirls(allGirls, sc);
                break;
            case 3:
                // 处理个人信息输入和匹配
                handleUserInfoAndMatch(allGirls, sc);
                break;
            default:
                System.out.println(ANSI_RED + "无效的选择" + ANSI_RESET);
        }

        sc.close();
    }

    // 处理已有女孩信息修改（优化：循环遍历，避免硬编码）
    private static void handleExistingGirls(List<Person> allGirls, Scanner sc) {
        for (int i = 0; i < allGirls.size(); i++) {
            Person girl = allGirls.get(i);
            System.out.println("------------------------------------------");
            System.out.println(girl.getName() + "'s message");
            System.out.println("Do you want to change " + girl.getName() + "'s message? (yes/no)");
            String change = sc.next().toLowerCase(); // 转小写，兼容大小写输入

            if (change.equals("yes")) {
                addGirls(girl, sc); // 复用Scanner
                girl.choice();
            } else {
                girl.choice();
            }
        }
    }

    // 处理添加新女孩（修复逻辑顺序，优化循环）
    private static void handleAddNewGirls(List<Person> allGirls, Scanner sc) {
        System.out.println("------------------------------------------");
        System.out.println("Do you want to add new girls? (yes/no)");
        String add = sc.next().toLowerCase();

        while (add.equals("yes")) {
            Person newGirl = new Person();
            addGirls(newGirl, sc);
            allGirls.add(newGirl); // 先添加到列表，再展示信息
            newGirl.choice();

            System.out.println("------------------------------------------");
            System.out.println("Do you want to add another girl? (yes/no)");
            add = sc.next().toLowerCase();
        }
    }

    // 处理个人信息输入和匹配
    private static void handleUserInfoAndMatch(List<Person> allGirls, Scanner sc) {
        System.out.println("------------------------------------------");
        System.out.println("You are the man who want to meet these girls. ");
        System.out.println("What's your name?");
        String userName = sc.next();
        System.out.println("What's your age?");
        int userAge = sc.nextInt();
        System.out.println("What's your personality?");
        String userPersonality = sc.next();
        System.out.println("Who's your favourite girl? (input name)");
        String favGirlName = sc.next();

        System.out.println("--------------------------------------------");
        System.out.println("Which girl you want to search? (input name)");
        String targetName = sc.next();
        boolean found = false;

        for (Person girl : allGirls) {
            if (Objects.equals(targetName, girl.getName())) {
                found = true;
                int compatibility = 0;
                boolean canMeet = false;

                // 计算匹配度
                if (Objects.equals(userPersonality, girl.getPersonality())) {
                    compatibility += 40;
                    canMeet = true;
                }
                if (userAge == girl.getAge()) {
                    compatibility += 35;
                    canMeet = true;
                }
                if (girl.getName().equals(favGirlName)) {
                    compatibility += 25;
                    canMeet = true;
                }

                // 输出结果
                if (canMeet) {
                    System.out.println(userName + ", you can meet " + girl.getName());
                }
                System.out.println("Your compatibility with " + girl.getName() + " is: " + compatibility + "%");
                System.out.println("Hope you have a good date!");
                break;
            }
        }

        if (!found) {
            System.out.println(userName + ", I can't find the girl named " + targetName);
        }
    }

    // 录入/修改女孩信息（复用Scanner，避免新建）
    public static void addGirls(Person girl, Scanner sc) {
        System.out.println("Please enter the new name: ");
        girl.setName(sc.next());
        System.out.println("Please enter the new age: ");
        girl.setAge(sc.nextInt());
        sc.nextLine(); // 吸收换行符
        System.out.println("Please enter the new personality: ");
        girl.setPersonality(sc.next());
    }
}

// 定义Person类（非public，可与Main类放在同一文件）
class Person {
    // 私有属性
    private String name;
    private int age;
    private String personality;

    // 无参构造
    public Person() {}

    // 有参构造
    public Person(String name, int age, String personality) {
        this.name = name;
        this.age = age;
        this.personality = personality;
    }

    // getter和setter方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPersonality() {
        return personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
    }

    // 展示女孩信息的方法
    public void choice() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Personality: " + this.personality);
    }
}