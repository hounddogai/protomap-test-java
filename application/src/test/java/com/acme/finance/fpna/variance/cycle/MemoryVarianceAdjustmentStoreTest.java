package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceAdjustmentStore store = VarianceAdjustmentStores.newMemoryVarianceAdjustmentStore();
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("code-849", "title-164");
        store.save(item);
        VarianceAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
