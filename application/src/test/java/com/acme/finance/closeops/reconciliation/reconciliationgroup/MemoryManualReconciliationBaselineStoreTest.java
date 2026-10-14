package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualReconciliationBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualReconciliationBaselineStore store = ManualReconciliationBaselineStores.newMemoryManualReconciliationBaselineStore();
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("code-141", "title-331");
        store.save(item);
        ManualReconciliationBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
