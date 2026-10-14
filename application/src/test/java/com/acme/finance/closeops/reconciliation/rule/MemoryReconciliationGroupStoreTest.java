package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationGroupStore store = ReconciliationGroupStores.newMemoryReconciliationGroupStore();
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("code-609", "label-367");
        store.save(item);
        ReconciliationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
