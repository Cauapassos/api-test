package teste.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teste.demo.Repository.UserRepository;
import teste.demo.domain.User;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public User inserirUsuario(User user){
        return userRepository.save(user);
    }
    public List<User> listarUsuarios(){
        return userRepository.findAll();
    }
    public String deletarUsuario(Integer id){
        userRepository.deleteById(id);
        return "Usuario" + id + "Apagado";
    }
    public User atualizerUsuario(User user, Integer id){
        User userAntigo = userRepository.findById(id).orElseThrow();
        if(user.getName() != null){
            userAntigo.setName(user.getName());
        }
        if(user.getEmail()!= null){
            userAntigo.setEmail(user.getEmail());
        }
        return userRepository.save(userAntigo);
    }
}
