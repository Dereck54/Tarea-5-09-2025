package tarea_5_09_2025;
import java.util.Scanner;
public class Ejercicio_No2 {
    public static void main(String[] args) {
        int i, n;
        String op="SI";
        int[] v = new int[9];
        Scanner sc = new Scanner(System.in);
        System.out.println("Vector de 8 numero");
        System.out.println("Ingrese 8 numero");
        for(i=1;i<9;i++){
            System.out.println("Ingrese el numero: "+i);
            v[i]=sc.nextInt();  
        }
        do{
            System.out.println("Consultar una nota: ");
            n=sc.nextInt();
            System.out.println("La nota en la pocision "+n+" es "+v[n-1]);  
            System.out.println("quiere consultar otra nota? ");
            op=sc.next().toUpperCase();
        }while(op.equals("SI"));
    } 
}
