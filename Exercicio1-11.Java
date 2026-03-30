package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 1 – Soma de dois números
//Crie um programa que:
//1. Leia dois números inteiros
//2. Calcule a soma entre eles
//3. Exiba o resultado
public class ex1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = 0;
        int n2 = 0;
        System.out.println("Digite o primeiro valor: ");
        n1 = sc.nextInt();
        System.out.println("Digite o segundo valor: ");
        n2 = sc.nextInt();
        int soma = n1 + n2;
        System.out.println("O resultado da equação " + n1 + " + "
        + n2 + " é igual a: " + soma + ".");
    }

    
    
    
    package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 2 – Média simples
//Crie um programa que:
//1. Leia duas notas (double)
//2. Calcule a média
//3. Mostre o resultado
public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double n1 = 0;
        double n2 = 0;
        System.out.println("Digite a primeira nota: ");
        n1 = sc.nextDouble();
        System.out.println("Digite a segunda nota: ");
        n2 = sc.nextDouble();
        double media = (n1 + n2) / 2;
        System.out.println("A média desse aluno é: " + media + ".");
    }
}




package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 3 – Área de um retângulo
//Crie um programa que:
//1. Leia largura e altura
//2. Calcule a área
//3. Exiba o resultado
public class ex3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double altura = 0;
        double largura = 0;
        System.out.println("Digite a altura do retângulo: ");
        altura = sc.nextDouble();
        System.out.println("Digite a largura do retângulo: ");
        largura = sc.nextDouble();
        double area = largura * altura;
        System.out.println("A área do retângulo é: " + area + ".");
    }
}




package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 4 – Conversão de idade
//Crie um programa que:
//1. Leia a idade em anos
//2. Converta para meses
//3. Exiba o resultado
public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int idadeAnos = 0;
        int idadeMeses = 0;
        System.out.println("Quantos anos você tem?");
        idadeAnos = sc.nextInt();
        idadeMeses = idadeAnos * 12;
        System.out.println("Você já está vivo fazem " + idadeMeses + " meses :)");
    }
}




package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 5 – Salário com bônus
//Crie um programa que:
//1. Leia o salário de um funcionário
//2. Calcule um bônus de 10%
//3. Mostre o salário final
public class ex5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double salarioFunc = 0;
        System.out.println("Digite o valor do seu salário: ");
        salarioFunc = sc.nextDouble();
        double salarioFinal = salarioFunc + (salarioFunc * 0.10);
        System.out.printf("O salário final com o bônus aplicado será de R$%.2f", salarioFinal);
    }
}





package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 6 – Consumo de combustível
//Crie um programa que:
//1. Leia a distância percorrida (km)
//2. Leia o combustível gasto (litros)
//3. Calcule o consumo médio
public class ex6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int distanciaKM = 0;
        int combustivelLT = 0;
        System.out.println("Qual foi a distância percorrida em KM? ");
        distanciaKM = sc.nextInt();
        System.out.println("Quantos litros de combustivel foram gastos? ");
        combustivelLT = sc.nextInt();
        int consumo = (distanciaKM / combustivelLT);
        System.out.println("O consumo de combustível foi de: " + consumo);
    }
}





package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 7 – Conversão de moeda
//Crie um programa que:
//1. Leia um valor em reais
//2. Converta para dólares
//3. Exiba o resultado
public class ex7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double valorBRL = 0;
        double cotacaoDolar = 0.2;
        System.out.println("Digite o valor que deseja converter: ");
        valorBRL = sc.nextDouble();
        double conversao = valorBRL * cotacaoDolar;
        System.out.println("R$"+ valorBRL+ " equivale a US$" + conversao);
    }
}





package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 8 – Volume de uma caixa
//Crie um programa que:
//1. Leia comprimento, largura e altura
//2. Calcule o volume
public class ex8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double comprimento = 0;
        double largura = 0;
        double altura = 0;
        System.out.println("Digite o comprimento da caixa:");
        comprimento = sc.nextDouble();
        System.out.println("Digite a largura da caixa:");
        largura = sc.nextDouble();
        System.out.println("Digite a altura da caixa:");
        altura = sc.nextDouble();
        double volume = (comprimento * largura * altura);
        System.out.println("O volume da caixa é de: " + volume);
    }
}




package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 9 – Horas trabalhadas
//Crie um programa que:
//1. Leia horas trabalhadas
//2. Leia valor por hora
//3. Calcule o salário
public class ex9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int horasTrabalhadas = 0;
        double valorHora = 0;
        System.out.println("Digite a quantidade de horas trabalhadas: ");
        horasTrabalhadas = sc.nextInt();
        System.out.println("Digite o valor em reais pago por hora trabalhada: ");
        valorHora = sc.nextDouble();
        double salario = (horasTrabalhadas * valorHora);
        System.out.println("O salário é de RS$" + salario);
    }
}





package com.mycompany.mavenproject1;
import java.util.Scanner;

//Exercício 10 – Antecessor e sucessor
//Crie um programa que:
//1. Leia um número inteiro
//2. Mostre o antecessor e o sucessor
public class ex10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        System.out.println("Digite um número: ");
        numero = sc.nextInt();
        int sucessor = (numero + 1);
        int antecessor = (numero - 1);
        System.out.println("O número digitado foi " + numero + " , seu antecessor é "+ antecessor + " e seu sucessor é " + sucessor + ".");
    }
}





package com.mycompany.mavenproject1;
import java.util.Scanner;

//Crie um programa que:
//1. Leia três notas (double)
//2. Leia três pesos (double)
//3. Calcule a média ponderada
//4. Exiba o resultado
public class ex11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double n1 = 0;
        double n2 = 0;
        double n3 = 0;
        double p1 = 0;
        double p2 = 0;
        double p3 = 0;
        System.out.println("Digite a nota 1:");
        n1 = sc.nextDouble();
        System.out.println("Digite o peso 1:");
        p1 = sc.nextDouble();
        System.out.println("Digite a nota 2:");
        n2 = sc.nextDouble();
        System.out.println("Digite o peso 2:");
        p2 = sc.nextDouble();
        System.out.println("Digite a nota 3:");
        n3 = sc.nextDouble();
        System.out.println("Digite o peso 3:");
        p3 = sc.nextDouble();
        double media = (n1*p1 + n2*p2 + n3*p3) / (p1 + p2 + p3);
        System.out.println("Média ponderada: "+ media);
    }
}

























































package com.mycompany.mavenproject1;
import java.util.Scanner;

//Crie um programa que:
//1. Leia três notas (double)
//2. Leia três pesos (double)
//3. Calcule a média ponderada
//4. Exiba o resultado
public class ex11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double n1 = 0;
        double n2 = 0;
        double n3 = 0;
        double p1 = 0;
        double p2 = 0;
        double p3 = 0;
        System.out.println("Digite a nota 1:");
        n1 = sc.nextDouble();
        System.out.println("Digite o peso 1:");
        p1 = sc.nextDouble();
        System.out.println("Digite a nota 2:");
        n2 = sc.nextDouble();
        System.out.println("Digite o peso 2:");
        p2 = sc.nextDouble();
        System.out.println("Digite a nota 3:");
        n3 = sc.nextDouble();
        System.out.println("Digite o peso 3:");
        p3 = sc.nextDouble();
        double media = (n1*p1 + n2*p2 + n3*p3) / (p1 + p2 + p3);
        System.out.println("Média ponderada: "+ media);
    }
}