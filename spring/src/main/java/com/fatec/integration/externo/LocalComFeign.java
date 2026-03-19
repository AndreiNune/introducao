package com.fatec.integration.externo;

import org.springframework.cloud.openfeign.FeignClient;


@FeignClient(
        name = "ViaCep",
        url = "https://viacep.com.br")
public interface LocalComFeign {

}
