package week4;
class TeaShop{
    String TeaShopName;
    int cupPrice;
    int SoldCup;
    int employees;


    public TeaShop(String teaShopName, int cupPrice, int soldCup, int employees) {
        this.TeaShopName = teaShopName;
        this.cupPrice = cupPrice;
        this.SoldCup = soldCup;
        this.employees = employees;
    }
}

public class cafe {
    public static void main(String[] args){

        TeaShop obj= new TeaShop("Klns cafe",20,10,4);
        System.out.println(obj.cupPrice);
//        String BranchName="Begumpet cafe";
//        int PricePerCup=10;
//        int cupSold=20;
//        int Employees=2;
//
//        String BranchName1="Lingampally";
//        int PricePerCup2=20;
//        int cupSold2=10;
//        int Employees2=4;
//
//        System.out.println(BranchName);
//        System.out.println(PricePerCup);
//        System.out.println(cupSold);
//        System.out.println(Employees);

    }
}
