package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        FundSlotStore store = FundSlotStores.newMemoryFundSlotStore();
        FundSlot item = FundSlots.newFundSlot("code-678", "name-189");
        store.save(item);
        FundSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
