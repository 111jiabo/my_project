/* 
import java.util.Scanner;
public class 练习java {
    public static void main (String[] arg){
        Scanner input= new Scanner(System.in);
        System.out.print("请输入你的年龄：");
        int age=input.nextInt();
        System.out.println("你的年龄是："+age);
        input.close(); 
    }

}     
*/  // input.nextInt();  input.nextFloat();  input.nextDouble();  input.next();字符串输出


//for-each循环
/*class FOrEach{
    public static void main(String[] arg){
        char[] a={'a','b','c'};
        for(char c:a){
            System.out.println(c);
        }
    }
}*/
/* 数组
int[] age;
age = new int[5];
多维数组
int[][] a = new int[3][4];
String[][][] data = new String[3][4][2];
*/

 /*class Person{
    private int age;
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age=age;
    }
 }
 class Main{
    public static void main(String[] args){
        Person p=new Person();
        p.setAge(18);
        System.out.println("年龄："+p.getAge());
    }
  

 }*/

/*
class Lamp {
    turnOn() {...}
}

//创建对象
Lamp l1 = new Lamp();

//访问方法turnOn()
l1.turnOn(); 
*/

/*class light{
    boolean isOn;
    void turnOn(){//方法
        isOn=true; //初始值为true的变量
        System.out.println("灯?"+isOn);
    }
    void turnUp(){//方法
        isOn=false;
        System.out.println("灯?"+isOn);
    }
}
class Main{
    public static void main(String[] args){
    light li=new light(); //创建对象
    li.turnOn();//调用方法
    li.turnUp();
    }
}*/

/*public class 练习java {
    public static void main(String[] args) {
    
        //使用sqrt()方法
        System.out.print("4的平方根是: " + Math.sqrt(4));  // Math.sqrt(4)  4的平方根
    }
}*/


/*class Main {

    public static void main(String[] args) {
        System.out.println("即将遇到一种方法。");

        //调用方法
        myMethod();

        System.out.println("方法已成功执行！");
    }

    // method definition
    private static void myMethod(){
        System.out.println("从myMethod()内部打印!");
    }
} */




//构造函数的重载
/*class Company {

    String domainName;

    //没有参数的构造函数
    public Company(){  //方法名
        this.domainName = "default";
    }

    //具有单个参数的构造函数
    public Company(String domainName){    //方法名
        this.domainName = domainName;
    }

    public void getName(){
        System.out.println(this.domainName);
    }

    public static void main(String[] args) {
        //不带参数调用构造函数
        Company defaultObj = new Company();

        //使用单个参数调用构造函数
        Company nhoooObj = new Company("(cainiaojc.com)");
        defaultObj.getName();
        nhoooObj.getName();
    }
} */
/*Java 中允许一个类有多个构造函数（称为 “构造函数重载”），这些构造函数的方法名相同（都与类名一致），但参数列表不同（参数数量、类型或顺序不同）。

当用 new 创建对象时，JVM 会根据 new 后面括号中的参数数量和类型，自动匹配并调用对应的构造函数：

    如果 new 后面的括号没有参数（如 new Company()），则调用无参构造函数（Company()）；
    如果 new 后面的括号有参数（如 new Company("xxx")），则调用参数列表匹配的构造函数（Company(String domainName)）。
*/

/*class Main {
    int instVar;

    Main(int instVar){
        this.instVar = instVar;
        System.out.println("this引用= " + this);
    }

    public static void main(String[] args) {
        Main obj = new Main(1);
        System.out.println("对象引用= " + obj);
    }
}*/

/*instanceof 关键字   result= objectName instanceof className;
class Main{
public static void main(String[] arg){
    String name="cainiaojc";
    nteger age = 18;
    System.out.println("name是String的实例吗: "+ (name instanceof String));
    System.out.println("age是Integer的实例吗: "+ (age instanceof Integer));
    }
}
*/
