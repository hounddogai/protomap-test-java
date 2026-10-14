package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedFilingSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedFilingSummaryStore store = WeightedFilingSummaryStores.newMemoryWeightedFilingSummaryStore();
        WeightedFilingSummary item = WeightedFilingSummaries.newWeightedFilingSummary("code-457", "title-505");
        store.save(item);
        WeightedFilingSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
