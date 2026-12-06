package stage.ifm.orderservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.*;
import stage.ifm.orderservice.query.model.Product;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LigneCommande {
    @Id
    private String LigneCommandeId;
    private Integer quantite;
    private Double prixUnitaire;
    private Double remise;
    private String productId;
    @ManyToOne
    private Commande commande;
    @Transient
    private Product product;

}
