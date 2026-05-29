public class Main{
    public static void main (String[] args){
    Empleado emp = new Empleado("mikaela", 1.00);
    emp.informacioncliente();
    }
}

 class Empleado{
    String nombre;
    private double salario;

    Empleado (String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }
    double getsalario(){
        return this.salario;
    }
    double salarioanual(){
        return this.salario * 12;
    }
    void informacioncliente(){
        System.out.println("el nombre del empelado es:"+ " " + nombre);
        System.out.println("el salario del empleado es:"+ " " + salario);
        System.out.println("el salario anual del empleado es:" + " " + salarioanual());
    }
}