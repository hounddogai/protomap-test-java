package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseSlotStore store = PeriodCloseSlotStores.newMemoryPeriodCloseSlotStore();
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("code-925", "name-740");
        store.save(item);
        PeriodCloseSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
