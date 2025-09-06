package tarea_5_09_2025;
import java.util.Scanner;
public class Ejercicio_No4 {
    public static void main(String[] args) {
        int i, n, par, inp;
        String op;
        int[] v=new int[10];
        Scanner sc=new Scanner(System.in);
        System.out.println("Programa que pida 10 numeros");       
        do{           
        par=0;
        inp=0;   
        System.out.println("Ingrese 10 numeros:");
        for(i=0;i<10;i++){
            v[i]=sc.nextInt();
        }
        for(i=0;i<10;i++){
            if (v[i] % 2 == 0) {
                    par++;
                } else {
                    inp++;
                }
        }      
            System.out.println("Numeros pares: "+par); 
            System.out.println("Numeros impares: "+inp);                   
            System.out.println("\n Lista de numeros pares:");
            for (i = 0; i < 10; i++) {
                if (v[i] % 2 == 0) {
                    System.out.print(v[i] + " ");
                }
            }
            System.out.println("\nLista de numeros impares:");
            for (i = 0; i < 10; i++) {
                if (v[i] % 2 != 0) {
                    System.out.print(v[i] + " ");
                }
            }
            System.out.println("\n");          
            System.out.println("Quiere continuar?");
            op=sc.next().toUpperCase();
        }while(op.equals("SI"));    
    } 
}
