package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRemeasurementSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRemeasurementSummaryStore store = RollingRemeasurementSummaryStores.newMemoryRollingRemeasurementSummaryStore();
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("code-187", "title-940");
        store.save(item);
        RollingRemeasurementSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
