package Sistema_de_Controle_de_Estacionamento;

import java.util.Random;
import java.util.Scanner;

class Veiculo {
    String placa;
    String tipo;
    int horarioEntrada;

    Veiculo(String placa, String tipo, int horarioEntrada) {
        this.placa = placa;
        this.tipo = tipo;
        this.horarioEntrada = horarioEntrada;
    }
}

class Estacionamento {

    void entradaVeiculo(Veiculo v) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Horário de saída: ");
        int horarioSaida = sc.nextInt();

        int horas;

        // conta passando da meia-noite
        if (horarioSaida >= v.horarioEntrada) {
            horas = horarioSaida - v.horarioEntrada;
        } else {
            horas = (24 - v.horarioEntrada) + horarioSaida;
        }

        double valor;

        if (horas <= 1) {
            valor = 10;
        } else {
            valor = 10 + ((horas - 1) * 5);
        }

        System.out.println("\n--- DADOS ---");
        System.out.println("Placa: " + v.placa);
        System.out.println("Tipo: " + v.tipo);
        System.out.println("Horário de entrada: " + v.horarioEntrada + "h");
        System.out.println("Horário de saída: " + horarioSaida + "h");
        System.out.println("Tempo estacionado: " + horas + " hora(s)");
        System.out.println("Valor total: R$ " + valor);

        sc.nextLine();

        System.out.print("Forma de pagamento: ");
        String pagamento = sc.nextLine();

        System.out.print("Pagamento aprovado? (true/false): ");
        boolean aprovado = sc.nextBoolean();

        if (!aprovado) {
            System.out.println("Pagamento não autorizado.");
        } else {
            System.out.println("Saída liberada.");
        }
    }
}
