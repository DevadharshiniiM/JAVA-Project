package project2;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Enter the action plan");
        System.out.println("1.insert the details");
        System.out.println("2.print the informatin one by one");
        System.out.println("3.normal print of object");
        System.out.println("Enter 4 to terminate the proces");

        int n=sc.nextInt();
        ArrayList list=new ArrayList();


        while(n!=4){
            sc.nextLine();

            if(n==1){
                System.out.println("Enter the name");
                String name=sc.next();
                System.out.println("Enter the owner name");
                String ownerName=sc.next();

                    list.add(new Bakery(name,ownerName));
            }
            else if(n==2){
                if(list.size()==0) {
                    System.out.println("the list is empty");
                }
                for(Object i:list){
                    System.out.println(i);
                }
            } else if (n==3) {
//                System.out.println(list);
                ArrayList de=new ArrayList();
                System.out.println("Enter the name to search");
                String nam=sc.next();
                for(int i=0;i<list.size();i++){
                    Bakery h=(Bakery)list.get(i);
                    if(nam.equals(h.bakeryName)){
                        de.add(list.get(i));
                    }
                }

                if(de.isEmpty()){
                    System.out.println("No users found");
                }else{
                    System.out.println(de);
                }
            }
            else if(n==4){
                System.exit(0);
            }
            else{
                System.out.println("Invalid input");
            }

            System.out.println("Do you want to continue?");
            String choice=sc.next();
            if(!choice.equals("yes")){
                System.out.println("your program is terminated");
                return;
            }
            System.out.println("Enter the action plan");
            System.out.println("1.insert the details");
            System.out.println("2.print the informatin one by one");
            System.out.println("3.normal print of object");
            System.out.println("Enter 4 to terminate the proces");
            n=sc.nextInt();
        }
    }
}


    class Bakery  {
        String bakeryName;
        String ownerName;




        //override
        public String toString() {
            return "Bakery{" +
                    "BakerylName='" + bakeryName + '\'' +
                    ", ownerName='" + ownerName + '\'' +
                    '}';
        }

        Bakery(String BakeryName, String ownerName){
        this.bakeryName=bakeryName;
        this.ownerName=ownerName;
}

        }