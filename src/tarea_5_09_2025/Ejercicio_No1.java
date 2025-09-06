package tarea_5_09_2025;
import java.util.Scanner;
public class Ejercicio_No1 {
    public static void main(String[] args) {
        int i;
        int[] n = new int[6];
        Scanner sc=new Scanner(System.in);
        System.out.println("Vectores de 5 numero");
        for(i=1;i<6;i++){          
            System.out.println("Ingrese el "+i+" numero");
            n[i]=sc.nextInt();
            
        }
        System.out.println("El numero 1 es: "+n[1]);
        System.out.println("El numero 2 es: "+n[2]);
        System.out.println("El numero 3 es: "+n[3]);
        System.out.println("El numero 4 es: "+n[4]);
        System.out.println("El numero 5 es: "+n[5]);
    } 
}
