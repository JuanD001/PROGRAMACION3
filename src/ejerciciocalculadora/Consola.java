package ejerciciocalculadora;

import java.util.Scanner;

public class Consola {

    public static void main(String[] args) {
        int dato=0;
        double n=0, n3=0, n1=0,n2=0;
        CalculadoraBrain objeto = new CalculadoraBrain();
        Scanner entrada = new Scanner (System.in);
        do{
        System.out.println("***BIENVENIDO***");
        System.out.println("Escoga una de las siguientes opciones: ");
        System.out.println("1. SUMA \n2. RESTA \n3. COSENO \n4. MULTIPLICACION \n5. DIVISION \n6. SENO \n7. TANGENTE \n8. RAIZ \n9. POTENCIA \n10. IVA \n0. CERRAR");
        dato = entrada.nextInt();
        String datos = dato+"";
        if(dato==1 || dato == 2 || dato==4 || dato==5){
            System.out.println("Ingrese el dato 1 y el dato 2");
            n1=entrada.nextDouble();
            n2=entrada.nextDouble();  
        }else if(dato == 3 || dato == 6 || dato == 7){
            System.out.println("Ingrese el valor para hallar su coseno, seno o tangente: ");
            n=entrada.nextDouble();
        }else if(dato == 8 || dato==9){
            System.out.println("Ingrese el dato 1 (base o radicando) y el dato 2 (potencia o radicador)");
            n=entrada.nextDouble();
            n3=entrada.nextDouble();}
        else if(dato==10){
            System.out.println("Ingrese el dato 1 (valor del producto) y el dato 2 (porcentaje que corresponde al IVA)");
            n=entrada.nextDouble();
            n3=entrada.nextDouble();
        }
        
        switch(datos){
            case "1":
                System.out.println("El resultado de la suma es: "+objeto.suma(n1, n2));
                break;
                
            case "2":
                System.out.println("El resultado de la resta es: "+objeto.resta(n1, n2));
                break;
                
            case "3":
                System.out.println("El resultado del coseno es: "+objeto.coseno(n));
                break;
                
            case "4":
                System.out.println("El resultado de la multiplicacion es: "+objeto.multiplicacion(n1, n2));
                break;
                
            case "5":
                System.out.println("El resultado de la division es: "+objeto.division(n1, n2));
                break;
                   
            case "6":
                System.out.println("El resultado del seno es: "+objeto.seno(n));
                break;
                
            case "7":
                System.out.println("El resultado de la tangente es: "+objeto.tangente(n));
                break;
                
            case "8":
                System.out.println("El resultado de la raiz es: "+objeto.raiz(n, n3));
                break;
                
            case "9":
                System.out.println("El resultado de la potencia es: "+objeto.potencia(n, n3));
                break;
                
                
            case "10":
                System.out.println("El valor del IVA es: "+objeto.iva(n, n3));
                break;
        }
    }while(dato!=0);
    }
    
}
