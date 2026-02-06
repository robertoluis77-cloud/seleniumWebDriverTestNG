package com.qa.testngdemo;

public class ContadorVocales {

	public static void main(String[] args) {
		
		String frase = "Hola Mundo en Java";
        int contadorVocales = 0;

        // Convertimos a minúsculas para simplificar la comparación
        String fraseEnMinusculas = frase.toLowerCase();

        // Iteramos sobre cada carácter del string
        for (int i = 0; i < fraseEnMinusculas.length(); i++) {
            char caracterActual = fraseEnMinusculas.charAt(i);

            // Verificamos si el carácter es una vocal
            if (caracterActual == 'a' || caracterActual == 'e' || caracterActual == 'i' || caracterActual == 'o' || caracterActual == 'u') {
                contadorVocales++;
            }
        }

        // Imprimimos el resultado
        System.out.println("El número de vocales en la frase es: " + contadorVocales);
    }
}