package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientLeaseSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientLeaseSlotStore store = LenientLeaseSlotStores.newMemoryLenientLeaseSlotStore();
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("code-535", "title-718");
        store.save(item);
        LenientLeaseSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
