package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientReconciliationBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientReconciliationBaselineStore store = LenientReconciliationBaselineStores.newMemoryLenientReconciliationBaselineStore();
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("code-60", "label-909");
        store.save(item);
        LenientReconciliationBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
