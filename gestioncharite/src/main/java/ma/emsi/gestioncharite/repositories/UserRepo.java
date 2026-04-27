package ma.emsi.gestioncharite.repositories;
import ma.emsi.gestioncharite.entities.Users;
import ma.emsi.gestioncharite.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Long>{
}

