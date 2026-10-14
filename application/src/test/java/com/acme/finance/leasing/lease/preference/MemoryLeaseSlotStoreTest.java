package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseSlotStore store = LeaseSlotStores.newMemoryLeaseSlotStore();
        LeaseSlot item = LeaseSlots.newLeaseSlot("code-986", "label-65");
        store.save(item);
        LeaseSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
