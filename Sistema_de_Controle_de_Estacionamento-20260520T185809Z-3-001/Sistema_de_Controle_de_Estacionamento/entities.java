package Sistema_de_Controle_de_Estacionamento;

import java.util.Random;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Placa do veículo: ");
        String placa = sc.nextLine();

        System.out.print("Tipo do veículo: ");
        String tipo = sc.nextLine();

        boolean vagas;

        // moto tem mais chance de vaga
        if (tipo.equalsIgnoreCase("moto")) {
            vagas = random.nextInt(100) < 80;
        } else {
            vagas = random.nextInt(100) < 50;
        }

        if (vagas) {
            System.out.println("\nHá vagas.");
        } else {
            System.out.println("\nSem vagas seu bosta.");
            return;
        }

        System.out.print("Horário de entrada: ");
        int horarioEntrada = sc.nextInt();

        Veiculo v1 = new Veiculo(placa, tipo, horarioEntrada);

        Estacionamento est = new Estacionamento();

        est.entradaVeiculo(v1);
    }
}