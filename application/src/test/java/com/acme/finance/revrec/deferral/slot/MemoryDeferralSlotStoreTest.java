package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralSlotStore store = DeferralSlotStores.newMemoryDeferralSlotStore();
        DeferralSlot item = DeferralSlots.newDeferralSlot("code-982", "title-709");
        store.save(item);
        DeferralSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
