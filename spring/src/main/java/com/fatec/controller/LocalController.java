package com.fatec.controller;


import com.fatec.controller.dto.request.LocalRequest;
import com.fatec.controller.dto.response.LocalResponse;
import com.fatec.controller.adapter.LocalControllerAdapter;
import com.fatec.repository.LocalRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.fatec.entity.Local;

@RestController
public class LocalController {

        public final LocalRepository localRepositoryRepository;

        public LocalController(LocalRepository LocalRepository) {
            this.localRepository = localRepository;
        }

        @PostMapping("/cliente/cadastrar")
        public LocalResponse salvar(@RequestBody LocalRequest request) {
            Local local = LocalControllerAdapter.castRequest(request);
            Local localSalvo = localRepository.salve(local);
            return LocalControllerAdapter.castResponse(localSalvo);
        }

}

