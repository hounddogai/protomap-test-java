package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationRollupStore store = ReconciliationRollupStores.newMemoryReconciliationRollupStore();
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("code-413", "label-990");
        store.save(item);
        ReconciliationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
