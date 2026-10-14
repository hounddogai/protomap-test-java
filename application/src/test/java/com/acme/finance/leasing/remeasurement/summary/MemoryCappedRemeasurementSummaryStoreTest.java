package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedRemeasurementSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedRemeasurementSummaryStore store = CappedRemeasurementSummaryStores.newMemoryCappedRemeasurementSummaryStore();
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("code-613", "label-740");
        store.save(item);
        CappedRemeasurementSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
