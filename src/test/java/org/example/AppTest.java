package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class AppTest {
    @Test
    void testListWork() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        assertEquals(1, list.size());
        assertEquals(1, list.get(0));
        list.remove(0);
        assertTrue(list.isEmpty());
    }
}