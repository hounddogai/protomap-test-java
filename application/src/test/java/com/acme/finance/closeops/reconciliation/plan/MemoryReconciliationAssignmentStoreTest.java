package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationAssignmentStore store = ReconciliationAssignmentStores.newMemoryReconciliationAssignmentStore();
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("code-521", "name-266");
        store.save(item);
        ReconciliationAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
