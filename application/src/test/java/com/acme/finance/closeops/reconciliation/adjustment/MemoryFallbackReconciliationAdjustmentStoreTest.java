package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackReconciliationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackReconciliationAdjustmentStore store = FallbackReconciliationAdjustmentStores.newMemoryFallbackReconciliationAdjustmentStore();
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("code-841", "label-328");
        store.save(item);
        FallbackReconciliationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
