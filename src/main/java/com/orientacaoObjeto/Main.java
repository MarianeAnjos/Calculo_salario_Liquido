package com.orientacaoObjeto;

import java.math.BigDecimal;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nomeFuncionario;
        Integer numeroHorasMensaisTrabalhadas = 0;
        double valorHora = 0.0;

        Integer quantidadeDependentes = 0;
        double salarioBruto = 0.0;

        System.out.println("Informe seu valor hora");
        double vh = Double.parseDouble(scanner.nextLine());
        valorHora = vh;

        System.out.println("Informe sua quantidade de horas mensais ");
        String hm = scanner.nextLine();
        numeroHorasMensaisTrabalhadas = Integer.valueOf(hm);

        salarioBruto = valorHora* numeroHorasMensaisTrabalhadas;

        System.out.println("O salario bruto é igual: "+  salarioBruto);

        double valorInss = 0.0;
        double aliquota = 0.0;
        double parcelaDeduzir = 0.0;

        if (salarioBruto <= 1518 ){
            parcelaDeduzir = 0;
            aliquota = 7.50;
        } else if (salarioBruto > 1518 && salarioBruto <= 2793.88 ){
            parcelaDeduzir= 22.77;
            aliquota = 9;
        } else if(salarioBruto > 2793.88 && salarioBruto <= 4190.83 ){
            parcelaDeduzir = 106.60;
            aliquota = 12;
        } else if( salarioBruto > 4190.83 && salarioBruto <= 8157.41){
            parcelaDeduzir = 190.42;
            aliquota = 14;
        }

        valorInss = ((salarioBruto * aliquota)/100) - parcelaDeduzir;

        if (valorInss > 951.63){
            valorInss = 951.63;
        }
        System.out.println(valorInss);

        System.out.println("Informe a quantidade de dependentes");
        String dp = scanner.nextLine();
        quantidadeDependentes= Integer.valueOf(dp);

        salarioBruto = salarioBruto - (189.59 * quantidadeDependentes) - valorInss;

        double aliquotaIrrf = 0.0;
        double parcelaDeduzirIrrf = 0.0;
        double valorIrrf = 0.0;
        double salarioLiquido = 0.0;

        if (salarioBruto <= 2259.20 ){
            aliquotaIrrf = 0;
            parcelaDeduzirIrrf = 0;
        } else if (salarioBruto > 2259.20 && salarioBruto <= 2828.65 ){
            aliquotaIrrf= 7.5;
            parcelaDeduzirIrrf = 169.44;
        } else if(salarioBruto > 2825.65 && salarioBruto <= 3751.05 ){
            aliquotaIrrf = 15;
            parcelaDeduzirIrrf = 381.44;
        } else if( salarioBruto > 3751.05 && salarioBruto <= 4664.68){
            aliquotaIrrf = 22.50;
            parcelaDeduzirIrrf = 662.77;
        } else  if(salarioBruto > 4664.68){
            aliquotaIrrf = 27.5;
            parcelaDeduzirIrrf = 896;
        }

        double salarioCalculoIrrf = salarioBruto - valorInss;

        valorIrrf =  ((salarioCalculoIrrf * aliquotaIrrf)/100) - parcelaDeduzirIrrf;

        salarioLiquido = salarioBruto - valorInss- valorIrrf;

        System.out.println(valorIrrf);
        System.out.println(salarioLiquido);

    }
}