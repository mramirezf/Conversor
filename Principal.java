import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String menu= """
                              **************************************************
                              Sea bienvenido/a al Conversor de Moneda =]
                              
                              1) Dolar =>>Peso Argentino
                              2) Peso Argentino =>> Dolar
                              3) Dolar =>> Real brasileño
                              4) Real brasileño =>> Dolar
                              5) Dolar =>> Peso colombiano
                              6) Peso colombiano =>> Dolar
                              7) Salir 
                              
                              Elija una opcion valida
                           ***************************************************""";

        int opcion = 0;
        ConsultaMoneda servicio = new ConsultaMoneda();

        while ( opcion !=7) {
            System.out.println(menu);
            opcion = teclado.nextInt();

            if(opcion==0 || opcion>7){
                System.out.println("Opcion no valida, ingrese 7 para salir");
            }

            switch (opcion) {

                case 1:
                    System.out.println("Ingrese el valor que desea convertir");
                    double valor1 = teclado.nextDouble();


                    convertir("USD", "ARS",valor1);
                    break;

                case 2 :
                    System.out.println("Ingrese el valor que desea convertir");
                    double valor2=teclado.nextDouble();

                    convertir("ARS", "USD",valor2);
                    break;


                case 3 :
                    System.out.println("Ingrese el valor que desea convertir");
                    double valor3=teclado.nextDouble();

                    convertir("USD", "BRL", valor3);
                    break;



                case 4 :
                    System.out.println("Ingrese el valor que desea convertir");
                    double valor4=teclado.nextDouble();

                    convertir ("BRL","USD",valor4);
                    break;


                case 5:
                    System.out.println("Ingrese el valor que desea convertir");
                    double valor5 = teclado.nextDouble();

                    convertir ("USD","COP",valor5);
                    break;


                case 6 :
                    System.out.println("Ingrese el valor que desea convertir");
                    double valor6=teclado.nextDouble();

                    convertir("COP", "USD",valor6);
                    break;

            }


        }
        }
        public static void convertir (String base, String objetivo, double valor){
            ConsultaMoneda servicio = new ConsultaMoneda();
            Monedas datos = servicio.consultaMoneda(base);

            double tasa = 0;

            switch ( objetivo){
                case "ARS" -> tasa=datos.conversion_rates().ARS();
                case "USD" -> tasa=datos.conversion_rates().USD();
                case "BRL" -> tasa=datos.conversion_rates().BRL();
                case "COP" -> tasa=datos.conversion_rates().COP();
            }
            double resultado =  valor * tasa;

            System.out.println("El valor " + valor+ " ["+base+"] corresponde al valor final de =>> "+resultado+  "["+objetivo+"]");
            System.out.println();


        }



        }








