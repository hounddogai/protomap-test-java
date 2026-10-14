package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRemeasurementRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRemeasurementRollupStore store = LenientRemeasurementRollupStores.newMemoryLenientRemeasurementRollupStore();
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("code-360", "label-424");
        store.save(item);
        LenientRemeasurementRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
