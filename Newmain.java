package secuenciales;

/**
 *
 * @author kevin quintero
 */
public class Newmain {

  
    public static void main(String[] args) {
  
    
    String username="aprendiz";
     
       double salariobase=2000000;
       double descuento1=0.05;
       double descuento2=0.04;
       double elsalariFinal;
       double descuentouno;
       double descuentodos;
       double salarioneto;
     
       //proceso
      descuentouno= salariobase*descuento1;
      descuentodos=salariobase*descuento2;
      salarioneto=descuentouno+descuentodos;
       
       System.out.print(username + " tu promedio final es " + salarioneto + " nivel superado");
}   
}