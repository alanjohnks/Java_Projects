package com.bprj.orm;

import com.bprj.orm.core.DatabaseConnection;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
