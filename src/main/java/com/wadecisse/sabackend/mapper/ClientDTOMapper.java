package com.wadecisse.sabackend.mapper;

import com.wadecisse.sabackend.dto.ClientDTO;
import com.wadecisse.sabackend.entites.Client;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class ClientDTOMapper implements Function<Client,ClientDTO> {

    @Override
    public ClientDTO apply(Client client) {
        return  new ClientDTO(client.getId(), client.getEmail(), client.getTelephone());
    }
}
