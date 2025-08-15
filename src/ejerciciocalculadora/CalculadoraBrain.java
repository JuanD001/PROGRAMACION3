package ejerciciocalculadora;

public class CalculadoraBrain {
    //atributos:
    
    public double n1, n2, result;
    
    //metodos:
    public double suma(double a, double b){
        return a+b;
    
    }
    public double resta (double a, double b){
        n1=a;
        n2=b;
        result=n1-n2;
        return result;
    }
    public double multiplicacion(double a, double b){
        return a*b;
    
    }
    public double division(double a, double b){
        return a/b;
    
    }
    public double coseno(double n){
        return Math.cos(n);
    
    }
    public double seno(double n){
        return Math.sin(n);
    
    }
    public double tangente(double n){
        return Math.tan(n);
    
    }
    public double potencia(double a, double b){
        return Math.pow(a, b);
    
    }
    public double raiz(double a, double b){
        return Math.pow(a, 1/b);
    
    }
    public double iva(double a, double b){
        return a*(b/100);
    
    }
}
