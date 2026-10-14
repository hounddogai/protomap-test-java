package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementSlotStore store = RemeasurementSlotStores.newMemoryRemeasurementSlotStore();
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("code-191", "name-617");
        store.save(item);
        RemeasurementSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
