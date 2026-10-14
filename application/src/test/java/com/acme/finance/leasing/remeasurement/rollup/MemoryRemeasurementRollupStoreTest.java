package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementRollupStore store = RemeasurementRollupStores.newMemoryRemeasurementRollupStore();
        RemeasurementRollup item = RemeasurementRollups.newRemeasurementRollup("code-312", "title-695");
        store.save(item);
        RemeasurementRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
