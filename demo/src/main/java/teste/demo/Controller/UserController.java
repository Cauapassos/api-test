package teste.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import teste.demo.Service.UserService;
import teste.demo.domain.User;

import java.util.List;

@Controller
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
    @PostMapping
    public User inserirUser(@RequestBody User user){
        return userService.inserirUsuario(user);
    }
    @GetMapping()
    public List<User> getUsers(){
        return userService.listarUsuarios();
    }
    @DeleteMapping("/delete/{id}")
    public String deletarUser (@PathVariable Integer id){
        return userService.deletarUsuario(id);
    }
    @PutMapping("/atualizar/{id}")
    public User atualizarUsuario(@RequestBody User user, @PathVariable Integer id){
        return userService.atualizerUsuario(user, id);
    }
}
