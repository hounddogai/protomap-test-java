package com.acme.finance.leasing.remeasurement.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementSummaryStore store = RemeasurementSummaryStores.newMemoryRemeasurementSummaryStore();
        RemeasurementSummary item = RemeasurementSummaries.newRemeasurementSummary("code-470", "title-741");
        store.save(item);
        RemeasurementSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
