package estacionamento;

import java.time.Duration;
import java.time.LocalTime;

public class Registro {

    Veiculo veiculo;
    String horaEntrada;
    String horaSaida;


    public Registro(String horaEntrada, Veiculo veiculo) {

        this.horaEntrada = horaEntrada;
        this.veiculo = veiculo;

    }//construtor reguistro


    //vamos usar metodos dentro do objeto e eles vao ser metodos static dentro dele
    //pois nao vamos criar objeto dentro desse metodo, pq os metodos dentro sao statics
    public double calcularValor() {

        LocalTime inicio, fim;
        double valor;
        long minutos;


        //quando tem dois ou mais metodos sobre um nome chama isso de sobrecarga dos parametros
        //no caso o parse vai acntecer isso
        //string sequencia de caracteres
        //menos nao pode usar nos objetos pq sao objetos entao nao da pra fzr hora entrada - hora saida

        inicio = LocalTime.parse(horaEntrada);
        inicio = LocalTime.parse(horaSaida);

        //tem que descrever como vc quer o horario
        minutos = Duration.between(inicio, fim).toMinutes();

        valor = minutos * 0.75;

        return valor;
    }


}//objeto registro
