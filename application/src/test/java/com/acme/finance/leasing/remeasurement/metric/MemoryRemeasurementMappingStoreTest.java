package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementMappingStore store = RemeasurementMappingStores.newMemoryRemeasurementMappingStore();
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("code-628", "title-974");
        store.save(item);
        RemeasurementMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
