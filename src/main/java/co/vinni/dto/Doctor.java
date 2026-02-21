package co.vinni.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Doctor {
    private String nombre;
    private String identificacion;

    public Doctor() {
        this.nombre = "";
        this.identificacion = "";
    }
}
