package ni.uam.edu.TestVerbal.modelo;

import lombok.Getter;
import lombok.Setter;
import net.sf.jasperreports.export.JsonExporterOutput;
import org.hibernate.validator.constraints.Length;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Evaluado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Hidden
    private Long id;
    @Required
    @Column(length = 80)
    private String primerNombre;
    @Column(length = 80)
    private String segundoNombre;
    @Column(length = 80)
    private String primerApellido;
    @Required
    @Column(length = 80)
    private String segundoApellido;
    private LocalDate fechaNacimiento;
    private Integer edad;
    @Column(length = 20)
    private String sexo;
    @Column(length = 120)
    private String estudios;
    @Column(length = 120)
    private String profesion;
}
