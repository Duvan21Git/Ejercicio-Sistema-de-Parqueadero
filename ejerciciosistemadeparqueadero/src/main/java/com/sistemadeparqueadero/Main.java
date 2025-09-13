package com.sistemadeparqueadero;

import com.sistemadeparqueadero.service.ParqueaderoServicio;

public class Main {
    public static void main(String[] args) {
        ParqueaderoServicio parqueadero = new ParqueaderoServicio();

        parqueadero.registrarEntrada("ABC123", 8);
        parqueadero.registrarEntrada("XYZ789", 9);

        parqueadero.registrarSalida("ABC123", 11);
        parqueadero.registrarSalida("XYZ789", 13);

        parqueadero.listarCarros();
    }
}