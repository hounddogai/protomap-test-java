package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationBaselineStore store = ReconciliationBaselineStores.newMemoryReconciliationBaselineStore();
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("code-423", "name-489");
        store.save(item);
        ReconciliationBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
