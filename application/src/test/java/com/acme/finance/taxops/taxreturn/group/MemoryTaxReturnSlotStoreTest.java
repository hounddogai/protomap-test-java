package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnSlotStore store = TaxReturnSlotStores.newMemoryTaxReturnSlotStore();
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("code-953", "title-64");
        store.save(item);
        TaxReturnSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
