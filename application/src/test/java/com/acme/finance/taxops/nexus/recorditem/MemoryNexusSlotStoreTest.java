package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusSlotStore store = NexusSlotStores.newMemoryNexusSlotStore();
        NexusSlot item = NexusSlots.newNexusSlot("code-826", "title-584");
        store.save(item);
        NexusSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
