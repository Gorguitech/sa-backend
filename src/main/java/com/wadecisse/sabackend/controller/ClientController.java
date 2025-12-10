package com.wadecisse.sabackend.controller;

import com.wadecisse.sabackend.dto.ClientDTO;
import com.wadecisse.sabackend.dto.ErrorEntity;
import com.wadecisse.sabackend.entites.Client;
import com.wadecisse.sabackend.service.ClientService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Stream;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "client")
public class ClientController {
    private ClientService clientService;
    @Autowired
    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
    }
    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public void creer(@RequestBody Client client){
        this.clientService.creer(client);
    }
    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public Stream<ClientDTO> recercher(){
        return this.clientService.rechercer();
    }
    //Premier methode pour gerer les exception
    /*@GetMapping(path = "{id}", produces = APPLICATION_JSON_VALUE)
    public ResponseEntity  lire(@PathVariable int id){
        try{
           Client client = this.clientService.lire(id);
           return ResponseEntity.ok(client);
        }catch(EntityNotFoundException exception){
           return ResponseEntity.status(BAD_REQUEST).body(new ErrorEntity(null,exception.getMessage())
           );
        }

    }*/

    @GetMapping(path = "{id}", produces = APPLICATION_JSON_VALUE)
    public Client lire(@PathVariable int id) {
        return this.clientService.lire(id);

    }

    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    @PutMapping(path ="{id}", consumes = APPLICATION_JSON_VALUE)
    public void modifier(@PathVariable int id ,@RequestBody Client client){
        this.clientService.modifier(id  , client);
    }
    //Deuxieme methode pour gerer les exception
   /* @ResponseStatus(BAD_REQUEST)
    @ExceptionHandler({EntityNotFoundException.class})
    public ErrorEntity handleException(EntityNotFoundException exception){
        return new ErrorEntity(null,exception.getMessage());
    }*/
}