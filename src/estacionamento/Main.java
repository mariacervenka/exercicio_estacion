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
                case 2 -> registrarSaida();
                case 3 -> estacionados();
                case 4 -> imprimirReceita();
                case 5 -> System.out.println("ParkEasy agradece!");
                default -> System.out.println("opcao invalida");
            }

            //so pra nao ficar as coisas grudadasd
            System.out.println();

        } while(opcao !=5);

    }//main

    private static void imprimirReceita() {

        double valor = 0;

        for (int i = 0; i < indexRegistro; i++) {

            if (registro[i].horaSaida != null){

                valor +=registro[i].calcularValor();

            }

        }

        System.out.println("receita total R$: " +valor);

    }


    private static void registrarSaida() {

        String horaSaida;
        double valor;

        Registro registro = pesquisarRegistro();


        if (registro != null){

            System.out.println("hora de saida (hh:mm) : ");
            horaSaida = entrada.next();

            registro.horaSaida = horaSaida;

            valor = registro.calcularValor();//esse metodo faz parte do obj registro, ou seja ta dentro da classe registro

            System.out.println("valor total a pagar R$: " +valor);
        }

    }


    private static Registro pesquisarRegistro(){

        String placa;

        System.out.println("digite a placa para a pesquisa: ");
        placa = entrada.next().toUpperCase();


        //nao usar o .lenght pq ele pode estar preenchido sem vc saber e dai vai dar erro no codigo
        //so usa se souber que ta vazio
        for (int i = 0; i < indexRegistro; i++) {

           if (registro[i].veiculo.placa.equals(placa)){

               return registro[i];

           }//if

        }//for

        System.out.println("placa e veiculo nao encontrado no estacionamento");
        return null;  //se nao for verdade que o crro ta la vai retornar null


    }


    private static void estacionados() {

        for (int i = 0; i < indexRegistro; i++) {

            if (registro[i].horaSaida == null){

                System.out.println(registro[i].veiculo.placa);

            }//if

        }//for

    }//metodo veiculos estacionados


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
            veiculoEncontrado = veiculo[indexVeiculo];

            indexVeiculo++;

            //vai somar +1 no indexVeiculo para passar o vetor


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

    }//metodo pesquisar placa do carro veiculo



}//class
