package se.sprinto.hakan.personapp.dao;

import se.sprinto.hakan.personapp.exception.DataAccessException;
import se.sprinto.hakan.personapp.model.Person;

import java.util.List;

public interface PersonDAO {

    //CRUD-metoderna
    Person findById(Integer id) throws DataAccessException;

    void saveAll(List<Person> persons) throws DataAccessException;
}
