package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalVarianceSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalVarianceSlotStore store = RegionalVarianceSlotStores.newMemoryRegionalVarianceSlotStore();
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("code-107", "name-751");
        store.save(item);
        RegionalVarianceSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
