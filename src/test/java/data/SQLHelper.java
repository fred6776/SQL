package data;

import lombok.SneakyThrows;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLHelper {
    private static final QueryRunner runner = new QueryRunner();

    private SQLHelper() {
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/app", "app", "pass");
    }


    @SneakyThrows
    public static String getVerificationCode() {
        var codeSQL = "SELECT code FROM auth_codes ORDER BY created DESC LIMIT 1";
        var conn = getConnection();
        return runner.query(conn, codeSQL, new ScalarHandler<String>());
    }

    @SneakyThrows
    public static void cleanDb() {
        var connection = getConnection();

        runner.execute(connection, "SET FOREIGN_KEY_CHECKS = 0");

        runner.execute(connection, "TRUNCATE TABLE users;");
        runner.execute(connection, "TRUNCATE TABLE cards;");
        runner.execute(connection, "TRUNCATE TABLE auth_codes;");
        runner.execute(connection, "TRUNCATE TABLE card_transactions;");

        runner.execute(connection, "SET FOREIGN_KEY_CHECKS = 1");
    }
}