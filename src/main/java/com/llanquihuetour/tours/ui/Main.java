package com.llanquihuetour.tours.ui;

import com.llanquihuetour.tours.data.GestorDatos;
import com.llanquihuetour.tours.data.GestorServicios;
import com.llanquihuetour.tours.model.ServicioTuristico;
import com.llanquihuetour.tours.model.Tour;
import com.llanquihuetour.tours.service.TourService;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class Main {

    public static void main(String[] args) {

        GestorServicios gestor = new GestorServicios();

        List<ServicioTuristico> servicios = gestor.obtenerServicios();

        System.out.println("Servicios turísticos disponibles");
        System.out.println();

        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
            System.out.println("-------------------");
        }
    }
}
