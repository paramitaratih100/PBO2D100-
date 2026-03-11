/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author param
 */
public class person1 {
    //modifier yang digunakan
    private String name;
   private int age;
    private String city;
    //bagian constructor nya 
    person1(String name, int age, String city) {
        //bagian this keyword nya 
        this.name = name;
        this.age = age;
        this.city = city;
    }
    
    void Displayinfo() {
        System.out.println("nama : " + this.name);
        System.out.println("age : " + this.age);
        System.out.println("city : " + this.city);
    }
            
    public static void main(String[] args) {
        person1 p1 = new person1("Mita", 19, "Sidoarjo");
        p1.Displayinfo();
        
    }
    
}  

