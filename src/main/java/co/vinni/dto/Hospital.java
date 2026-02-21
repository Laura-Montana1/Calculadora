package co.vinni.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class Hospital {
    private String nombre;
    private String direcion;
    private List<Doctor> doctores;

    public Hospital() {
        this.doctores = new ArrayList<Doctor>();
    }
}
