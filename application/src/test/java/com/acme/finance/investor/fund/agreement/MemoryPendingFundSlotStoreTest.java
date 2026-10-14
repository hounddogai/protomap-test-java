package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingFundSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingFundSlotStore store = PendingFundSlotStores.newMemoryPendingFundSlotStore();
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("code-862", "name-381");
        store.save(item);
        PendingFundSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
