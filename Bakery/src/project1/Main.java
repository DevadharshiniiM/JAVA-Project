package project1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
     
     Bakery bk = new Bakery();
     bk.setOwnername("DEVADHARSHINI");
     bk.setBakeryname("DD'S FLAVOURS");
     bk.setServentcount(10);
     bk.setProduct1("MILK KOVA");
     bk.setProduct2("FINGERCHIPS");
    		 
     System.out.println(bk);
     
     
     Bakery bk1 = new Bakery();
     bk1.setOwnername("MONISHA");
     bk1.setBakeryname("MM'S FLAVOURS");
     bk1.setServentcount(12);
     bk1.setProduct1("LADOO");
     bk1.setProduct2("POTATO CHIPS");
    		 
     System.out.println(bk1);
     
     
     Bakery bk2 = new Bakery();
     bk2.setOwnername("SANTHOSHINI");
     bk2.setBakeryname("SS'S FLAVOURS");
     bk2.setServentcount(15);
     bk2.setProduct1("HALWA");
     bk2.setProduct2("PUFFS");
    		 
     System.out.println(bk2);
     
     List <Bakery>list = new ArrayList<>();
     list.add(bk);
     list.add(bk1);
     list.add(bk2);
     System.out.println(list);
     	
     
	}
}
     
     
     
     