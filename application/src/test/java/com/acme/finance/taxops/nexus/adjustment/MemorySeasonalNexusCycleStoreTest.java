package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalNexusCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalNexusCycleStore store = SeasonalNexusCycleStores.newMemorySeasonalNexusCycleStore();
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("code-588", "name-847");
        store.save(item);
        SeasonalNexusCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
