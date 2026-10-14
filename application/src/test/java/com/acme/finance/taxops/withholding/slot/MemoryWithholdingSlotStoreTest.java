package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingSlotStore store = WithholdingSlotStores.newMemoryWithholdingSlotStore();
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("code-636", "name-544");
        store.save(item);
        WithholdingSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
