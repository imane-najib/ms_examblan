package stage.ifm.customerservice.commands.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.customerservice.commands.commands.AddCustomerCommand;
import stage.ifm.customerservice.commands.dtos.AddNewCustomerRequestDTO;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public CustomerCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    public CompletableFuture<String> addNewCustomer(@RequestBody AddNewCustomerRequestDTO requestDTO){
        CompletableFuture<String> response = commandGateway.send(new AddCustomerCommand(
                UUID.randomUUID().toString(),
                requestDTO.nom(),
                requestDTO.adresse(),
                requestDTO.email(),
                requestDTO.telephone()
        ));
        return response;
    }
}
