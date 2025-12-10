package com.wadecisse.sabackend.service;

import com.wadecisse.sabackend.dto.ClientDTO;
import com.wadecisse.sabackend.entites.Client;
import com.wadecisse.sabackend.mapper.ClientDTOMapper;
import com.wadecisse.sabackend.repository.ClientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class ClientService {
    private final ClientDTOMapper clientDTOMapper;
    private final ClientRepository clientRepository;
    public ClientService(ClientDTOMapper clientDTOMapper, ClientRepository clientRepository) {
        this.clientDTOMapper = clientDTOMapper;
        this.clientRepository = clientRepository;
    }

    public void creer(Client client){
      Client clientDansLaBDD =  this.clientRepository.findByEmail(client.getEmail());
      if (clientDansLaBDD == null){
          this.clientRepository.save(client);
      }

    }
    //premmier methode dto
    /*public Stream<ClientDTO> rechercer(){
        return this.clientRepository.findAll()
                .stream().map(client -> new ClientDTO(client.getId(), client.getEmail(), client.getTelephone()));
    }*/
    //deuxiem methode dto avec cliendtomapper
    public Stream<ClientDTO> rechercer(){
        return this.clientRepository.findAll()
                .stream().map(clientDTOMapper);
    }



    public Client lire(int id) {
        Optional<Client> optionalClient = this.clientRepository.findById(id);
        return optionalClient.orElseThrow(
                () -> new EntityNotFoundException("Aucun client n'existe avec cet id " + id ));
    }
    public Client lireOuCreer(Client clientAcreer){
        Client clientDansLaBDD =  this.clientRepository.findByEmail(clientAcreer.getEmail());
        if (clientDansLaBDD == null){
            clientDansLaBDD = this.clientRepository.save(clientAcreer);
        }
        return clientDansLaBDD;
    }

    public void modifier(int id, Client client) {
        Client clientDansLaBDD = this.lire(id);
        if(clientDansLaBDD.getId() == client.getId()){
            clientDansLaBDD.setEmail(client.getEmail());
            clientDansLaBDD.setTelephone(client.getTelephone());
            this.clientRepository.save(clientDansLaBDD);
        }
    }
}
