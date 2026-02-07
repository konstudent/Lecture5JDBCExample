import com.company.data.SqliteDB;

import java.sql.SQLException;

public class InitMain {
    static void main(String[] args) throws SQLException {
        SqliteDB DB = new SqliteDB("sample.db");

        var conn = DB.getConnection();
        var stat = conn.createStatement();

        stat.executeUpdate("drop table if exists users");
        stat.executeUpdate("drop table if exists user");
        stat.executeUpdate("create table users(id integer primary key, name string, surname string, gender boolean)");
        stat.executeUpdate("insert into users values (null, 'Alice','Smith',false)");
        stat.executeUpdate("insert into users values (null,'Bob','Smith',true)");
        stat.executeUpdate("insert into users values (null,'Charlie','Johnson',true)");
        stat.executeUpdate("insert into users values (null,'John','Wick',false)");
    }
}
