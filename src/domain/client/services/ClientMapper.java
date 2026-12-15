package com.example.deliverybooks.domain.client.services;

import com.example.deliverybooks.domain.client.services.ClientMapper;
import com.example.deliverybooks.domain.client.model.Client;
import com.example.deliverybooks.domain.services.dtos.InputClientDTO;
import com.example.deliverybooks.domain.services.dtos.ResponseClientDTO;

public class ClientMapper {
    public static ResponseDtoClient DtoFromEntity(Client c) {

        return new ResponseDtoClient(
                c.getLegalID(),
                c.getClientID(),
                c.getEmail(),
                c.getPhone(),
                c.getAddress(),
                c.getName(),
                c.getBirthDate());
    }

    public static InputDtoClient EntityDtoFromEntity(Client c) {
        return new InputDtoClient(
                c.getLegalID(),
                c.getEmail(),
                c.getPhone(),
                c.getAddress(),
                c.getName(),
                c.getBirthDate());
    }
}
