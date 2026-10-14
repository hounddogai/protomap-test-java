package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledNavSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledNavSlotStore store = ScheduledNavSlotStores.newMemoryScheduledNavSlotStore();
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("code-178", "label-581");
        store.save(item);
        ScheduledNavSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
