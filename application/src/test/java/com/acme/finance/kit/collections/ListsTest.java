package com.acme.finance.kit.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ListsTest {
    @Test
    void chunksIntoBatches() {
        List<Integer> items = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7));
        List<List<Integer>> chunks = Lists.chunk(items, 3);
        assertEquals(3, chunks.size(), "chunks");
        assertEquals(1, chunks.get(2).size(), "last chunk");
    }

    @Test
    void filtersAndCounts() {
        List<Integer> items = new ArrayList<>(List.of(4, 9, 15, 16, 23, 42));
        List<Integer> even = Lists.filter(items, n -> n % 2 == 0);
        assertEquals(3, even.size(), "even");
        Map<String, Integer> counts = Lists.countBy(
                items,
                n -> {
                    if (n > 10) {
                        return "big";
                    }
                    return "small";
                });
        assertEquals(4, counts.getOrDefault("big", 0), "big");
    }

    @Test
    void dropsRepeatedStrings() {
        assertEquals(2, Lists.uniqueStrings(new ArrayList<>(List.of("a", "b", "a"))).size(), "unique");
    }
}
