package com.company.data;

import com.company.data.interfaces.IDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqliteDB implements IDB {
    private String dbName;

    private Connection connection;

    public SqliteDB(String dbName) {
        setDbName(dbName);
    }

    @Override
    public Connection getConnection() {
        String connectionUrl = "jdbc:sqlite:"+ dbName;
        try {
            if (connection != null && !connection.isClosed()) {
                return connection;
            }

            // Establish the connection
            connection = DriverManager.getConnection(connectionUrl);

            return connection;
        } catch (Exception e) {
            System.out.println("failed to connect to a sqlite db: " + e.getMessage());

            return null;
        }
    }

    public String getDbName() {
        return dbName;
    }

    public void setDbName(String dbName) {
        this.dbName = dbName;
    }

    public void close() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ex) {
                System.out.println("Connection close error: " + ex.getMessage());
            }
        }
    }

}
