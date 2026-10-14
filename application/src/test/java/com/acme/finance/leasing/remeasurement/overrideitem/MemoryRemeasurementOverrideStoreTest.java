package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementOverrideStore store = RemeasurementOverrideStores.newMemoryRemeasurementOverrideStore();
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("code-864", "title-980");
        store.save(item);
        RemeasurementOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
