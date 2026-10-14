package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationMilestoneStore store = ReconciliationMilestoneStores.newMemoryReconciliationMilestoneStore();
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("code-588", "label-31");
        store.save(item);
        ReconciliationMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
