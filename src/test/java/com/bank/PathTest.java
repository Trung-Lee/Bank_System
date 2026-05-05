package com.bank;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PathTest {

    @Test
    public void testFilePathOS() {
        Path crossPlatfromPath = Paths.get("config", "database.properties");

        assertEquals("config", crossPlatfromPath.getParent().toString());
    }
}