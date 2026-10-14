package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingAdjustmentStore store = WithholdingAdjustmentStores.newMemoryWithholdingAdjustmentStore();
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("code-748", "label-663");
        store.save(item);
        WithholdingAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
