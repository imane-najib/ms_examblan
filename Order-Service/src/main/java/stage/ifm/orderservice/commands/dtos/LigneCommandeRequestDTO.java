package stage.ifm.orderservice.commands.dtos;

public record LigneCommandeRequestDTO(String id,Integer quantite, Double prixUnitaire,Double remise,String productId) {
}
