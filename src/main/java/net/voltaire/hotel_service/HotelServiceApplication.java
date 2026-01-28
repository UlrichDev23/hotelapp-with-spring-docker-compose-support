package net.voltaire.hotel_service;

import net.voltaire.hotel_service.entities.Reservation;
import net.voltaire.hotel_service.entities.ReservationStatus;
import net.voltaire.hotel_service.repository.ReservationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HotelServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelServiceApplication.class, args);

	}
	@Bean
	CommandLineRunner start(ReservationRepository reservationRepository){
		return args->{
			reservationRepository.saveAll(
					List.of(
							Reservation.builder().title("RES 1").price(1200).status(ReservationStatus.CREATED).build(),
							Reservation.builder().title("RES 2").price(2300).status(ReservationStatus.CREATED).build(),
							Reservation.builder().title("RES 3").price(4500).status(ReservationStatus.CREATED).build()
					)
			);
		};
	}

}
