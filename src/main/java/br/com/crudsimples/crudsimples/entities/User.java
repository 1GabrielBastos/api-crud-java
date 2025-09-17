package br.com.crudsimples.crudsimples.entities;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

@Entity
@Table(name = "tb_nome")
public class User {

   @Id
   @GeneratedValue (strategy = GenerationType.IDENTITY)
   private Long Id;

    private String name;
    private int phone;
    private String email;
}
