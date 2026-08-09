public class Task1Driver
{
    public static void main(String [] args)
    {
        //Fruit
        Fruit f1 = new Fruit();
        f1.setDetails("Mango","Yellow",80);
        System.out.println(f1.getDetails());

        //Laptop
        Laptop l = new Laptop();
        l.setDetails("Dell",16,65000);
        System.out.println(l.getDetails());

        //Employee
        Employee e1 = new Employee();
        e1.setDetails(101,"Rahul",45000);
        System.out.println(e1.getDetails());
    }
}

class Fruit{
    String name;
    String color;
    int price;

    public void setDetails(String n,String c,int p)
    {
        name=n;
        color=c;
        price =p;
    }
    public String getDetails(){
        return "Fruit Name is:" +name+ "\tColor is: " +color + "\tPrice is: " +price;
    }
}

class Laptop {
    String brand;
    int ram;
    int price;

    public void setDetails(String b,int r,int p)
    {
        brand =b;
        ram =r;
        price=p;
    }
    public String getDetails(){
        return "Brand is : "+brand +"\tRam is: " +ram + "GB\tPrice is :" +price;
    }
}

class Employee{
    int id;
    String name;
    int salary;

    public void setDetails(int i, String n, int s){
        id =i;
        name =n;
        salary =s;
    }
    public String getDetails (){
        return "Employee ID: " +id + "\t Name is : "  +name + "\tSalary is : " +salary;
    }
}

