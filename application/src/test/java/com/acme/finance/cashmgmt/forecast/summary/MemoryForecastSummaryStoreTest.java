package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastSummaryStore store = ForecastSummaryStores.newMemoryForecastSummaryStore();
        ForecastSummary item = ForecastSummaries.newForecastSummary("code-608", "title-476");
        store.save(item);
        ForecastSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
