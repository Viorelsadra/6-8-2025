//Object class
public class friend {
  String nama;  
  int usia;
  String cita;
  String hobi;
  String smp;

  public friend(String n, int u, String c, String h, String s){
    nama=n;
    usia=u;
    cita=c;
    hobi=h;
    smp=s;
  }

  public void print() {  
    System.out.println(nama);
    System.out.println("usia :" +usia);
    System.out.println(cita);
    System.out.println(hobi);

  }
}
