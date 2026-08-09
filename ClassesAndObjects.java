class Nokia
{

  private int mic;
  private int cam;

  void setValue()
{
   mic =2;
   cam = 40;

}

 void display()
{

  System.out.println(mic);
  System.out.println(cam);

}
  


}




class ClassesAndObjects
{
       //ek java file ke andar sirf ek hi class public ho sakti hai.
       //java me koi bhi class private ya protected nhi hoti hai.but inner class private ya protectd ho sakti hai.
       //hm class ke andar bhi class bna sakte hai jisko inner class bola jata hai.


 public static void main(String[] args)
{


  Nokia n1 = new Nokia();
             n1.display();
             n1.setValue();
             n1.display();

  

}



}
