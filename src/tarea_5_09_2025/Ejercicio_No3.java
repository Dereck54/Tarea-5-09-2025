package tarea_5_09_2025;
import java.util.Scanner;
public class Ejercicio_No3 {
    public static void main(String[] args) {
        int i, n;
        String op;
        int[] v=new int[6];
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingresar 6 numeros y mostrarlos de forma inversa");
        for(i=0;i<6;i++){
            do {
            System.out.println("Ingrese 6 numeros:");
            for (i=0;i<6;i++){
                v[i]=sc.nextInt();
            }
            System.out.println("Los numeros en orden inverso son:");
            for (i=5;i>=0;i--){
                System.out.println("Posicion "+(i+1)+": "+v[i]);
            }
            System.out.println("Desea ingresar otros 6 numeros?");
            op=sc.next().toUpperCase();
        } while (op.equals("SI"));
        }    
    } 
}
