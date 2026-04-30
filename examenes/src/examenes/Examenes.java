/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenes;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author abile
 */
public class Examenes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //Se agrega los String de entrada y regex de la expresion regular
        String entrada = """
                         El lenguaje Java es excelente. HTML y CSS son tecnologias-web
                         .El valor de PI es=3.1416.Los n\u00fameros 42 y 0.5 son ejemplos.
                         HOLA,MUNDO. Una palabra como eStUdIo es v\u00e1lida.67-5.4.3
                         Esto es un texto de prueba. 3. .5 12a 51-50 holaMundo. A B C 
                         MINUSCULAS minusculas MIXto mIxto 123 45.67 .78 99.""";

        String regex = "([0-9]+\\.[0-9]+|[0-9]+)|" //Grupo 1: Números (enteros o decimales) 
                + "([A-Za-z]*[A-Z]+[A-Za-z]*[a-z]+[A-Za-z]*)|" //Grupo 2: Palabras mixtas (mayúsculas y minúsculas combinadas) 
                + "([A-Z]{2,})|" //Grupo 3: Palabras solo mayúsculas 
                + "([a-z]{2,})|" //Grupo 4: Palabras solo minúsculas 
                + "([A-Za-z0-9\\.]+)"; //Invalidos 

        //Implementar el analisis con el uso del matcher.group
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(entrada);

        //Almacenar resultados usando la declaracion del ArrayList 
        ArrayList<String> numeros = new ArrayList<String>();
        ArrayList<String> mixto = new ArrayList<String>();
        ArrayList<String> mayusculas = new ArrayList<String>();
        ArrayList<String> minusculas = new ArrayList<String>();

        //Mostrar resultados 
        System.out.println("INVALIDOS:");

        while (matcher.find()) {
            if (matcher.group(1) != null) {
                numeros.add(matcher.group(1));

            } else if (matcher.group(2) != null) {
                mixto.add(matcher.group(2));

            } else if (matcher.group(3) != null) {
                mayusculas.add(matcher.group(3));

            } else if (matcher.group(4) != null) {
                minusculas.add(matcher.group(4));

            } else if (matcher.group(5) != null) {
                System.out.println(matcher.group(5));
            }
        }
        System.out.println("NUMEROS:" + numeros);
        System.out.println("MIXTO:" + mixto);
        System.out.println("MAYUSCULAS:" + mayusculas);
        System.out.println("MINUSCULAS:" + minusculas);
    }
}
