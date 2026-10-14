package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRemeasurementWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRemeasurementWindowStore store = LenientRemeasurementWindowStores.newMemoryLenientRemeasurementWindowStore();
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("code-275", "name-556");
        store.save(item);
        LenientRemeasurementWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
