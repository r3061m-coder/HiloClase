import java.util.Scanner;
public class Main {
    public static void main (String []args){
        Scanner leer = new Scanner(System.in);
        int op=0, i =0 ;     
        HiloEscribe hilos;
        Posicion pepe;
        pepe = new Posicion();
        hilos = new HiloEscribe(pepe);
        Posicion pos =new Posicion();
    do{
        try{
        System.out.println("MENU");
        System.out.println("1- Crear Hilo");
        System.out.println("2- Iniciar Hilo");
        System.out.println("3- Pausar Hilo");
        System.out.println("4- Continuar Hilo");
        System.out.println("5- Terminar Hilo");
        System.out.println("6- Mostrar Arreglo");
        System.out.println("7- Mostrar estado del Hilo");
        op=leer.nextInt();
    switch (op){
        case 1:
        hilos.setName("Hilo");
        hilos.setIni(0);
        System.out.println("Hilo creado");
        break;
        case 2:
        hilos.start();
        System.out.println("Se inicio Hilo");
        break;
        case 3:
        
        break;
        case 4:
        break;
        case 5:
        break;
        case 6:
        break;
        case 7:
        break;
        default: System.out.println("SALISTE DEL MENU");
               }
           }catch(InputMismatchException e){

           }
      }while (op!=8 );
 }
}
