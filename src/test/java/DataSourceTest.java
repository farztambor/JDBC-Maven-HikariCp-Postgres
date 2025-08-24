import org.junit.jupiter.api.Test;
import util.DataSource;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DataSourceTest {

    @Test
    void testConnection() throws Exception {
        try (Connection conn = DataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT 1")) {

            assertTrue(rs.next());
            int result = rs.getInt(1);
            System.out.println("SELECT 1 returned: " + result);
            assertEquals(1, result);
        }
    }
}
