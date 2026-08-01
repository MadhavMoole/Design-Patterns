package com.madhavmoole;

import io.github.cdimascio.dotenv.Dotenv;

public class AppConfig {
    public static final String MONGO_URL;

    static {
        Dotenv dotenv = Dotenv.load();
        MONGO_URL = dotenv.get("MONGO_URL");
    }
}
