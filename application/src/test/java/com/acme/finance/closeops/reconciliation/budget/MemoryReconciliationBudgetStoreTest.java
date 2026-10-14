package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationBudgetStore store = ReconciliationBudgetStores.newMemoryReconciliationBudgetStore();
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("code-162", "title-209");
        store.save(item);
        ReconciliationBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
