package guru.springframework.sfgpetclinic.controllers;

import guru.springframework.fauxspring.MapModel;
import guru.springframework.sfgpetclinic.model.Speciality;
import guru.springframework.sfgpetclinic.model.Vet;
import guru.springframework.sfgpetclinic.services.VetService;
import guru.springframework.sfgpetclinic.services.map.SpecialityMapService;
import guru.springframework.sfgpetclinic.services.map.VetMapService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class VetControllerTest {

    private VetController controller;

    @BeforeEach
    void setUp() {
        VetService service = new VetMapService(new SpecialityMapService());
        service.save(new Vet(
                1L,
                "Bob",
                "Thompson",
                Set.of(
                        new Speciality("cats"),
                        new Speciality("rabbits")
                )
        ));
        service.save(new Vet(
                2L,
                "Tom",
                "Wilson",
                Set.of(
                        new Speciality("dogs"),
                        new Speciality("parrots")
                )
        ));

        controller = new VetController(service);
    }

    @Test
    void listVets() {
        MapModel model = new MapModel();

        assertEquals("vets/index", controller.listVets(model));

        @SuppressWarnings("unchecked")
        Set<Vet> vetSet = (Set<Vet>) model.model.get("vets");

        Iterator<Vet> vetIterator = vetSet.iterator();
        Vet vet1 = vetIterator.next();
        Vet vet2 = vetIterator.next();

        assertFalse(vetIterator.hasNext());

        assertAll("Vets Properties Test",
                () -> assertAll("Bob Thompson Properties",
                        () -> assertEquals("Bob", vet1.getFirstName(), "First Name did not match"),
                        () -> assertEquals("Thompson", vet1.getLastName(), "Last Name did not match"),
                        () -> assertAll("Speciality Properties",
                                () -> assertEquals("cats", ((Speciality) (vet1.getSpecialities().toArray()[0])).getDescription()),
                                () -> assertEquals("rabbits", ((Speciality) (vet1.getSpecialities().toArray()[1])).getDescription())
                        )
                ),
                () -> assertAll("Tom Wilson Properties",
                        () -> assertEquals("Tom", vet2.getFirstName(), "First Name did not match"),
                        () -> assertEquals("Wilson", vet2.getLastName(), "Last Name did not match"),
                        () -> assertAll("Speciality Properties",
                                () -> assertEquals("dogs", ((Speciality) (vet2.getSpecialities().toArray()[0])).getDescription()),
                                () -> assertEquals("parrots", ((Speciality) (vet2.getSpecialities().toArray()[1])).getDescription())
                        )
                )
        );
    }
}