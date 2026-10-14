package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedTaxReturnSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedTaxReturnSlotStore store = CappedTaxReturnSlotStores.newMemoryCappedTaxReturnSlotStore();
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("code-501", "name-194");
        store.save(item);
        CappedTaxReturnSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
