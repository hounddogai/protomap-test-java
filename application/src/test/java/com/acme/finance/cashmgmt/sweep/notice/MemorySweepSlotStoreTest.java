package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepSlotStore store = SweepSlotStores.newMemorySweepSlotStore();
        SweepSlot item = SweepSlots.newSweepSlot("code-17", "name-722");
        store.save(item);
        SweepSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
