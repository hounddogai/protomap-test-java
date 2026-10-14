package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationOverrideStore store = ReconciliationOverrideStores.newMemoryReconciliationOverrideStore();
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("code-875", "label-608");
        store.save(item);
        ReconciliationOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
