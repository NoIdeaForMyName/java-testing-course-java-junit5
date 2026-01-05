package guru.springframework.sfgpetclinic.controllers;

import guru.springframework.fauxspring.MapModel;
import guru.springframework.sfgpetclinic.ControllerTests;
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

class VetControllerTest implements ControllerTests {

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

        assertEquals(2, ((Set<?>) model.model.get("vets")).size());
    }
}