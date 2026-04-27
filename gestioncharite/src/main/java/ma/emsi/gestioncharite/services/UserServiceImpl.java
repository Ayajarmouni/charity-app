package ma.emsi.gestioncharite.services;

import ma.emsi.gestioncharite.entities.Users;
import ma.emsi.gestioncharite.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public Users saveUser(Users user) {
        return userRepo.save(user);
    }
}