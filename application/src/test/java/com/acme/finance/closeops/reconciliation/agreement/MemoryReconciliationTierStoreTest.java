package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationTierStore store = ReconciliationTierStores.newMemoryReconciliationTierStore();
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("code-6", "name-116");
        store.save(item);
        ReconciliationTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
