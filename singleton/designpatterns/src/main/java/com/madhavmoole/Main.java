package com.madhavmoole;

import com.mongodb.client.MongoDatabase;
import com.madhavmoole.Database;

public class Main {
   
    public static void main(String[] args) {
        // Obtain the singleton MongoDatabase instance
        MongoDatabase mongoDatabase = Database.getInstance();
        // Print a simple confirmation that we have obtained the database object
        System.out.println("Obtained MongoDatabase instance: " + mongoDatabase.getName());
    }
}