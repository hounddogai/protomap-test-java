package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictWithholdingAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictWithholdingAdjustmentStore store = StrictWithholdingAdjustmentStores.newMemoryStrictWithholdingAdjustmentStore();
        StrictWithholdingAdjustment item = StrictWithholdingAdjustments.newStrictWithholdingAdjustment("code-187", "label-84");
        store.save(item);
        StrictWithholdingAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
