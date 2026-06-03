import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner teclado = new Scanner(System.in);
        double saldo = 50000; //saldo inicial
        int opcion;

        System.out.println("bienvenido al cajero");

        System.out.println("\n menu ");
        System.out.println("1 consultar el saldo");
        System.out.println("2 depositar dinero");
        System.out.println("3 retirar dinero");
        System.out.println("4 salir");
        System.out.println("selecciona una opcion");
        opcion = teclado.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("su saldo actual es $" + saldo);
                break;

            case 2:
                System.out.println("cantidad a depositar: $");
                double deposito = teclado.nextDouble();
                if (deposito > 0) {
                    saldo += deposito;
                    System.out.println("deposito exitoso nuevo saldo: $" + saldo);
                } else {

                    System.out.println("cantidad no valida");

                }
                break;

            case 3:

                System.out.println("cantidad a retirar: $");
                double retiro = teclado.nextDouble();
                if (retiro > 0) {
                    // validacion de saldo disponible
                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("retiro exitodo nuevo saldo $ " + saldo);
                    } else {
                        System.out.println("error: fondo insuficiente");
                    }
                } else {
                    System.out.println("cantidad no valida");
                }
                break;
            case 4:
                System.out.println("gracias por usar el sistema !adios¡");

            default:
                System.out.println("opcion invalida");
        }while (opcion != 4); //el bucle se repite hasta que el usuario eliga una de las 4 opciones
        teclado.close();
        }

        }



