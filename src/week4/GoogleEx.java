package week4;
class GoogleAccount{
    int id;
    String pwd;

    public void setPwd(String pwd){
        this.pwd=pwd;
    }
    public int getId(){
        return id;
    }
}
public class GoogleEx {
    public static void main(String[] args) {
       GoogleAccount obj = new GoogleAccount();
       System.out.println(obj.getId());
       obj.setPwd("2222");
    }

}
