package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalPoolThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalPoolThresholdStore store = SeasonalPoolThresholdStores.newMemorySeasonalPoolThresholdStore();
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("code-119", "name-495");
        store.save(item);
        SeasonalPoolThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
