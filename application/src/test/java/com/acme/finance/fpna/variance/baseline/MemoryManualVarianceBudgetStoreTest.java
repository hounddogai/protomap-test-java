package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualVarianceBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualVarianceBudgetStore store = ManualVarianceBudgetStores.newMemoryManualVarianceBudgetStore();
        ManualVarianceBudget item = ManualVarianceBudgets.newManualVarianceBudget("code-143", "label-367");
        store.save(item);
        ManualVarianceBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
