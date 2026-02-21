package co.vinni;

import co.vinni.dto.Doctor;
import co.vinni.dto.Hospital;
import co.vinni.servicios.GestorHospitales;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        hospital.setNombre("Central");
        hospital.setDirecion("Centro");

        Doctor doctor = new Doctor();
        doctor.setNombre("Juan");

        GestorHospitales gestor = new GestorHospitales();

        gestor.crear(hospital);
        gestor.adiccionarDocente(doctor);

        System.out.println(gestor.getHospital().getNombre());
        System.out.println(gestor.getHospital().getDirecion());

        for (Doctor doc : gestor.getHospital().getDoctores()) {
            System.out.println("Doctor: " + doc.getNombre());
        }

    }
}
