package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastScoreStore store = ForecastScoreStores.newMemoryForecastScoreStore();
        ForecastScore item = ForecastScores.newForecastScore("code-484", "name-423");
        store.save(item);
        ForecastScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
