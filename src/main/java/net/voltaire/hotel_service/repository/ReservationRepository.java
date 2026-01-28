package net.voltaire.hotel_service.repository;

import net.voltaire.hotel_service.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
