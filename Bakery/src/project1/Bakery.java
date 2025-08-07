package project1;

public class Bakery {
     private String ownername;
     private String bakeryname;
     private int servantcount;
     private String product1;
     private String product2;
     
// getter
public String getOwnername() {
	return ownername;
}
public String getBakeryname() {
	return bakeryname;
}
public int getServentcount() {
	return servantcount;
}

public String getProduct1() {
	return product1;
}
public String getProduct2() {
	return product2;
}

// setter

public void setOwnername(String ownername)
{
	this.ownername=ownername;
}

public void setBakeryname(String bakeryname)
{
	this.bakeryname=bakeryname;
}
public void setServentcount(int servantcount)
{
	this.servantcount=servantcount;
}

public void setProduct1(String product1)
{
	this.product1=product1;
}

public void setProduct2(String product2)
{
	this.product2=product2;
}

public String toString() {
	return "OwnerName: " +ownername+ " BakeryName: "+bakeryname+" ServantCount: "+servantcount+" Sweet: "+product1+" Savories: "+product2;
}
}