package ma.emsi.gestioncharite.repositories;

import ma.emsi.gestioncharite.entities.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipationRepo extends JpaRepository<Participation, Long> {
}