package se.sprinto.hakan.personapp.dao;

import se.sprinto.hakan.dbconnection.DatabaseManager;
import se.sprinto.hakan.personapp.exception.DataAccessException;
import se.sprinto.hakan.personapp.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PersonDAOImpl implements PersonDAO {


    @Override
    public Person findById(Integer id) throws DataAccessException {
        String sql = "SELECT * FROM person WHERE person_id = ?";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);) {

            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    Double income = rs.getDouble("income");
                    Integer personId = rs.getObject("person_id", Integer.class);
                    LocalDate date = rs.getDate("dob").toLocalDate();

                    return new Person(personId, firstName, lastName, date, income);

                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Ett fel uppstod i findById()", e);
        }
        return null;

    }

    @Override
    public void saveAll(List<Person> persons) throws DataAccessException {
        String sql = """
                INSERT INTO person(first_name, last_name, dob, income)
                VALUES(?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseManager.getInstance().getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                for (Person person : persons) {
                    preparedStatement.setString(1, person.getFirstName());
                    preparedStatement.setString(2, person.getLastName());
                    preparedStatement.setObject(3, person.getDob());
                    preparedStatement.setObject(4, person.getIncome());

                    int rows = preparedStatement.executeUpdate();

                }
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new DataAccessException("Fel i saveAll()", e);
        }
    }
}
