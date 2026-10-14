package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalVarianceCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalVarianceCycleStore store = SeasonalVarianceCycleStores.newMemorySeasonalVarianceCycleStore();
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("code-881", "name-791");
        store.save(item);
        SeasonalVarianceCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
