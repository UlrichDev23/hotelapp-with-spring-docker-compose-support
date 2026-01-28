package net.voltaire.hotel_service.web;

import net.voltaire.hotel_service.entities.Reservation;
import net.voltaire.hotel_service.repository.ReservationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ReservationRestController {
    private ReservationRepository reservationRepository;

    public ReservationRestController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @GetMapping("/reservations")
    List<Reservation> reservationList(){
        return reservationRepository.findAll();
    }

    @GetMapping("/reservations/{id}")
    Reservation findReservationById(@PathVariable Long id){
        return reservationRepository.findById(id).get();
    }
}
