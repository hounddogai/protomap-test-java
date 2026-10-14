package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementTargetStore store = RemeasurementTargetStores.newMemoryRemeasurementTargetStore();
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("code-817", "title-79");
        store.save(item);
        RemeasurementTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
