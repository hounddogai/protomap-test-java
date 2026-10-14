package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultSweepSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultSweepSlotStore store = DefaultSweepSlotStores.newMemoryDefaultSweepSlotStore();
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("code-166", "title-725");
        store.save(item);
        DefaultSweepSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
