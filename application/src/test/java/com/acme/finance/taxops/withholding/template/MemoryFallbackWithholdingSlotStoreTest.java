package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackWithholdingSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackWithholdingSlotStore store = FallbackWithholdingSlotStores.newMemoryFallbackWithholdingSlotStore();
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("code-630", "title-469");
        store.save(item);
        FallbackWithholdingSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
