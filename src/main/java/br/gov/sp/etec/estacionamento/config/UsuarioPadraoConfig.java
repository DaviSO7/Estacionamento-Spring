package br.gov.sp.etec.estacionamento.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.gov.sp.etec.estacionamento.model.Usuario;
import br.gov.sp.etec.estacionamento.repository.UsuarioRepository;
import br.gov.sp.etec.estacionamento.service.UsuarioService;

@Configuration
public class UsuarioPadraoConfig {

    @Value("${app.admin.email:admin@estacionamento.com}")
    private String emailAdmin;

    @Value("${app.admin.senha:1234!}")
    private String senhaAdmin;

    @Bean
    CommandLineRunner criarUsuarioPadrao(UsuarioRepository usuarioRepository, UsuarioService usuarioService) {
        return args -> {
            if (usuarioRepository.findByInputEmailCadastro(emailAdmin) == null) {
                Usuario admin = new Usuario();
                admin.setInputNomeCadastro("Administrador");
                admin.setInputEmailCadastro(emailAdmin);
                admin.setInputSenhaCadastro(senhaAdmin);
                usuarioService.cadastrarUsuario(admin);
            }
        };
    }
}