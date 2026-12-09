package clinic;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(uniqueConstraints={@UniqueConstraint(columnNames={"doctor","scheduled_at"}),@UniqueConstraint(columnNames={"patient_id","scheduled_at"})})
public class Visit {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @ManyToOne(optional=false) @JoinColumn(name="patient_id") public Patient patient;
    @Column(nullable=false) public String doctor;
    @Column(name="scheduled_at",nullable=false) public LocalDateTime scheduledAt;
    public Integer pulse;
    public Double temperature;
    @Column(length=2000) public String notes;
    public boolean completed;
}
