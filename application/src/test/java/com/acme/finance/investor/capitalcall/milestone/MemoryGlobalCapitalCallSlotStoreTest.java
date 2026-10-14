package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCapitalCallSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCapitalCallSlotStore store = GlobalCapitalCallSlotStores.newMemoryGlobalCapitalCallSlotStore();
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("code-760", "name-782");
        store.save(item);
        GlobalCapitalCallSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
