package uce.edu.web.api.auth.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.web.api.auth.domain.Usuario;
import uce.edu.web.api.auth.infraestructure.UsuarioRepository;

@ApplicationScoped
public class UsuarioService {

    @Inject
    private UsuarioRepository usuarioRepository;

    public void guardarUsuario(UsuarioRepresentation ur) {
        this.usuarioRepository.persist(this.mapToU(ur));

    }

    private Usuario mapToU(UsuarioRepresentation ur) {
        Usuario u = new Usuario();
        u.setId(ur.getId());
        u.setUsername(ur.getUsername());
        u.setPassword(ur.getPassword());
        u.setRole(ur.getRole());
        u.setToken(ur.getToken());
        return u;
    }

    private UsuarioRepresentation mapToUR(Usuario u) {
        UsuarioRepresentation ur = new UsuarioRepresentation();
        ur.setId(u.getId());
        ur.setUsername(u.getUsername());
        ur.setPassword(u.getPassword());
        ur.setRole(u.getRole());
        ur.setToken(u.getToken());
        return ur;
    }

}
