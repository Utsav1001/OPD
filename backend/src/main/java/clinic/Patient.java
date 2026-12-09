package clinic;
import jakarta.persistence.*;
@Entity
public class Patient {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @Column(nullable=false,length=100) public String name;
    public String gender;
    public int age;
    public String phone;
}
