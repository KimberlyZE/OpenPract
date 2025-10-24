package ni.edu.uam.UAM_APP.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Label;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
@Getter
@Setter

public class Estudiante {
    @Id
    private String cif;
    @Column(name= "Nombres", length=30, nullable=false)
    @Required(message = "Nombres no puede quedar vacio...")
    private String nombre;
    @Column(name= "Apellidos", length=30, nullable=false)
    @Required(message = "Apellidos no puede quedar vacio...")
    private String apellidos;
    LocalDate fechaNac;
}