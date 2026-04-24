package aula.deploy.ci_cd.services;

import aula.deploy.ci_cd.models.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    public List<Usuario> listar() {
        return List.of(
                new Usuario(1L, "Ana"),
                new Usuario(2L, "Carlos")
        );
    }
}
