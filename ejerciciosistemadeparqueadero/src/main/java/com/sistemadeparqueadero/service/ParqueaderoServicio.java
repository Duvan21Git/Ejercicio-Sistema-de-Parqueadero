package com.sistemadeparqueadero.service;

import com.sistemadeparqueadero.modelo.Carro;

import java.util.ArrayList;
import java.util.List;

public class ParqueaderoServicio {
    private List<Carro> carros;
    private final int TARIFA_POR_HORA = 2000;

    public ParqueaderoServicio() {
        carros = new ArrayList<>();
    }

    // Registrar entrada
    public void registrarEntrada(String placa, int horaEntrada) {
        Carro carro = new Carro(placa, horaEntrada);
        carros.add(carro);
        System.out.println("Entrada registrada para carro con placa: " + placa);
    }

    // Registrar salida
    public void registrarSalida(String placa, int horaSalida) {
        for (Carro carro : carros) {
            if (carro.getPlaca().equals(placa)) {
                carro.setHoraSalida(horaSalida);
                int horas = calcularHoras(carro);
                int total = calcularCosto(horas);
                System.out.println("Carro " + placa + " salió. Tiempo: "
                        + horas + " horas. Total a pagar: $" + total);
                return;
            }
        }
        System.out.println("Carro con placa " + placa + " no encontrado.");
    }

    // Calcular horas estacionadas
    private int calcularHoras(Carro carro) {
        return carro.getHoraSalida() - carro.getHoraEntrada();
    }

    // Calcular costo
    private int calcularCosto(int horas) {
        return horas * TARIFA_POR_HORA;
    }

    // Listar carros registrados
    public void listarCarros() {
        System.out.println("Carros en el parqueadero:");
        for (Carro carro : carros) {
            System.out.println("Placa: " + carro.getPlaca()
                    + " | Entrada: " + carro.getHoraEntrada()
                    + " | Salida: " + carro.getHoraSalida());
        }
    }
}
