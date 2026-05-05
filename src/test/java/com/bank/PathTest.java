package com.bank;

import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PathTest {

    @Test
    public void testFilePathOS() {
        String windowsPath = "config\\database.properties";
        File file = new File(windowsPath);

        assertEquals("config", file.getParent(), "Thu muc cha phai la 'config'");
    }
}