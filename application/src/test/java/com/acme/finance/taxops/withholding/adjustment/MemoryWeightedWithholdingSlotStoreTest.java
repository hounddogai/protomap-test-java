package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedWithholdingSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedWithholdingSlotStore store = WeightedWithholdingSlotStores.newMemoryWeightedWithholdingSlotStore();
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("code-860", "title-415");
        store.save(item);
        WeightedWithholdingSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
