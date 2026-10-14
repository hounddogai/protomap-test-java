package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureSlotStore store = ExposureSlotStores.newMemoryExposureSlotStore();
        ExposureSlot item = ExposureSlots.newExposureSlot("code-179", "label-539");
        store.save(item);
        ExposureSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
