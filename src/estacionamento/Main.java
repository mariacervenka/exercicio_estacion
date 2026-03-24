package estacionamento;

import java.util.Scanner;

public class Main {

    static Scanner entrada= new Scanner(System.in);
    static Veiculo[] veiculo = new Veiculo[5];
    static int indexVeiculo;
    static Registro[] registro = new Registro[20];
    static int indexRegistro;


    public static void main(String[] args) {

        int opcao;


        do {

            System.out.println("---- ESTACIONAMENTO PARK EASY ----");

            System.out.println("[1] entrada do veiculo");
            System.out.println("[2] saida do veiculo");
            System.out.println("[3] imprimir veiculos estacionados");
            System.out.println("[4] imprimir a receita");
            System.out.println("[5] finalizar");

            opcao = entrada.nextInt();


            switch (opcao){

                case 1 -> registrarEntrada();
                case 3 -> estacionados();
            }

        } while(opcao !=5);

    }//main

    private static void estacionados() {


    }


    private static void registrarEntrada() {

        String nome;
        String marca, modelo, placa;
        String horaEntrada;
        long cpf;


        Veiculo veiculoEncontrado = pesquisar();

        if (veiculoEncontrado == null) {

            System.out.println("nome do proprietario: ");
            nome = entrada.next();

            System.out.println("CPF do proprietario: ");
            cpf = entrada.nextLong();

            System.out.println("marca do carro: ");
            marca = entrada.next();

            System.out.println("modelo do carro: ");
            modelo = entrada.next();

            System.out.println("placa do carro: ");
            placa = entrada.next().toUpperCase();


            Proprietario proprietario = new Proprietario(nome, cpf);

            veiculo[indexVeiculo] = new Veiculo(proprietario, marca, modelo, placa);

            indexVeiculo++;
            //vai somar +1 no indexVeiculo para passar o vetor

        } else {

            System.out.println("hora de entrada (hh:mm) : ");
            horaEntrada = entrada.next();

            registro[indexRegistro] = new Registro(horaEntrada, veiculoEncontrado);
            indexRegistro++;

        }

    }// metodo registrar a entrada do veiculo se ele nao existir \antes


    private static Veiculo pesquisar(){

        String placa;

        System.out.println("digite a placa para a pesquisa: ");
        placa = entrada.next().toUpperCase();


        //nao usar o .lenght pq ele pode estar preenchido sem vc saber e dai vai dar erro no codigo
        //so usa se souber que ta vazio
        for (int i = 0; i < indexVeiculo; i++) {

            if (veiculo[i].placa.equals(placa)){

                return veiculo[i];
                //ele vai voltar o veiculo com  placa escrita caso seja verdade e esteja no estacionamento
            }//if

        }//for

        System.out.println("placa e veiculo nao encontrado no estacionamento");
        return null;  //se nao for verdade que o crro ta la vai retornar null

    }//metodo pesquisar placa do carro



}//class
