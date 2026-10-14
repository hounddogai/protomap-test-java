package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationVarianceStore store = ReconciliationVarianceStores.newMemoryReconciliationVarianceStore();
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("code-416", "label-93");
        store.save(item);
        ReconciliationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
