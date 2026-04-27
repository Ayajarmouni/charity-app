package ma.emsi.gestioncharite.controllers;

import ma.emsi.gestioncharite.entities.Users;
import ma.emsi.gestioncharite.entities.Users;
import ma.emsi.gestioncharite.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Méthode de test (CREATE)
    @PostMapping
    public Users createUser(@RequestBody Users user) {
        return userService.saveUser(user);
    }
}