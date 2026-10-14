package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRemeasurementMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRemeasurementMappingStore store = RollingRemeasurementMappingStores.newMemoryRollingRemeasurementMappingStore();
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("code-894", "name-233");
        store.save(item);
        RollingRemeasurementMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
