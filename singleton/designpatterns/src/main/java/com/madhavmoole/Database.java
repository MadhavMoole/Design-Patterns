package com.madhavmoole;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoException;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Database {
    // The singleton MongoDatabase instance. It is lazily initialized.
    private static MongoDatabase mongoDatabase;

    private Database() {
        // Private constructor to prevent external instantiation.
        // Initialize the MongoDB client and obtain the database.
        // Retrieve the MongoDB connection URL from AppConfig. It may be null if not set.
        String mongoUrl = AppConfig.MONGO_URL;
        if (mongoUrl == null || mongoUrl.isBlank()) {
            System.out.println("MONGO_URL not set; using default localhost connection.");
            mongoUrl = "mongodb://localhost:27017";
        }
        // Build the connection string from the resolved URL.
        ConnectionString connectionString = new ConnectionString(mongoUrl);
        ServerApi serverApi = ServerApi.builder()
                .version(ServerApiVersion.V1)
                .build();

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connectionString)
                .serverApi(serverApi)
                .build();

        try (MongoClient mongoClient = MongoClients.create(settings)) {
            try {
                // Send a ping to confirm a successful connection
                mongoDatabase = mongoClient.getDatabase("IHCLUAT");
                mongoDatabase.runCommand(new Document("ping", 1));
                System.out.println("Pinged your deployment. You successfully connected to MongoDB!");
            } catch (MongoException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Returns the singleton {@link MongoDatabase} instance, creating it on first use.
     */
    public static MongoDatabase getInstance() {
        if (mongoDatabase == null) {
            new Database();
        }
        return mongoDatabase;
    }
}
