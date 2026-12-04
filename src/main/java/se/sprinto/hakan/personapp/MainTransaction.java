package se.sprinto.hakan.personapp;

import se.sprinto.hakan.personapp.dao.PersonDAO;
import se.sprinto.hakan.personapp.dao.PersonDAOImpl;
import se.sprinto.hakan.personapp.exception.DataAccessException;
import se.sprinto.hakan.personapp.model.Person;

import java.time.LocalDate;
import java.util.List;

public class MainTransaction {


    static void main() {
        PersonDAO personDAO = new PersonDAOImpl();

        Person kalle = new Person(null, "Kalle", "Persson",
                LocalDate.parse("2010-01-01"), 10000.0);
        Person alva = new Person(null, "Alva", "Persson",
                LocalDate.parse("2010-01-01"), 10000.0);
        Person sandra = new Person(null, null, "Persson",
                LocalDate.parse("2010-01-01"), 10000.0);
        List<Person> persons = List.of(kalle, alva, sandra);

        try {
            personDAO.saveAll(persons);
        } catch (DataAccessException e) {
            e.printStackTrace();
        }

    }
}
