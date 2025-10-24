package ni.edu.uam.UAM_APP.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Label;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Getter
@Setter
public class Carrera {

    @Id
    @Column(name = "Codigo", length = 10, nullable = false)
    @Required(message = "El código de la carrera no puede quedar vacío...")
    private String codigo;

    @Column(name = "Nombre", length = 50, nullable = false)
    @Required(message = "El nombre de la carrera no puede quedar vacío...")
    private String nombre;

    @Column(name = "Facultad", length = 50, nullable = false)
    @Required(message = "Debe especificar la facultad a la que pertenece la carrera...")
    private String facultad;

}