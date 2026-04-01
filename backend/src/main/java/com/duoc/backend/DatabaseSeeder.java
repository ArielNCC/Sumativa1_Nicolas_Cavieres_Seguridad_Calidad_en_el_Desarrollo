package com.duoc.backend;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PetRepository petRepository;
    private final AppointmentRepository appointmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.password:password}")
    private String seedPassword;

    public DatabaseSeeder(
            UserRepository userRepository,
            PatientRepository patientRepository,
            PetRepository petRepository,
            AppointmentRepository appointmentRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.petRepository = petRepository;
        this.appointmentRepository = appointmentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedPatients();
        seedPets();
        seedAppointments();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) {
            return;
        }

        String hash = passwordEncoder.encode(seedPassword);

        User admin = new User("admin", "admin@test.cl", hash);

        User user = new User("user", "user@test.cl", hash);

        User vet = new User("veterinario", "vet@test.cl", hash);

        userRepository.saveAll(List.of(admin, user, vet));
    }

    private void seedPatients() {
        if (patientRepository.count() > 0) {
            return;
        }

        Patient p1 = new Patient("Luna", "Perro", "Labrador", 4, "Carla Mendez");

        Patient p2 = new Patient("Milo", "Gato", "Siames", 2, "Diego Rojas");

        Patient p3 = new Patient("Kira", "Perro", "Pastor Aleman", 6, "Valentina Soto");

        patientRepository.saveAll(List.of(p1, p2, p3));
    }

    private void seedPets() {
        if (petRepository.count() > 0) {
            return;
        }

        Pet pet1 = new Pet(
                "Nina",
                "Perro",
                "Mestizo",
                1,
                "Hembra",
                "Santiago",
                List.of("https://images.example.com/pets/nina-1.jpg"));
        pet1.setStatus("available");

        Pet pet2 = new Pet(
                "Tom",
                "Gato",
                "Europeo",
                3,
                "Macho",
                "Valparaiso",
                List.of("https://images.example.com/pets/tom-1.jpg"));
        pet2.setStatus("available");

        Pet pet3 = new Pet(
                "Rocky",
                "Perro",
                "Beagle",
                2,
                "Macho",
                "Concepcion",
                List.of("https://images.example.com/pets/rocky-1.jpg"));
        pet3.setStatus("adopted");

        petRepository.saveAll(List.of(pet1, pet2, pet3));
    }

    private void seedAppointments() {
        if (appointmentRepository.count() > 0) {
            return;
        }

        Appointment a1 = new Appointment(
                1,
                LocalDate.of(2026, 4, 5),
                LocalTime.of(9, 30),
                "Control anual",
                "Dr. Herrera");

        Appointment a2 = new Appointment(
                2,
                LocalDate.of(2026, 4, 7),
                LocalTime.of(11, 0),
                "Vacunacion",
                "Dra. Aguilar");

        Appointment a3 = new Appointment(
                3,
                LocalDate.of(2026, 4, 10),
                LocalTime.of(16, 15),
                "Revision de piel",
                "Dr. Paredes");

        appointmentRepository.saveAll(List.of(a1, a2, a3));
    }
}
