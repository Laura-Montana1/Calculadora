package co.vinni.servicios;

import co.vinni.dto.Doctor;
import co.vinni.dto.Hospital;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GestorHospitales {
    private Hospital hospital;

    public void crear(Hospital hospital){
        this.hospital = hospital;
    }
    public void adiccionarDocente(Doctor doctor){
        this.hospital.getDoctores().add(doctor);
    }
}
