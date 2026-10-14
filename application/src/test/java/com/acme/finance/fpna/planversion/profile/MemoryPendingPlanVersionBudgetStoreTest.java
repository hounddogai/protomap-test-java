package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingPlanVersionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingPlanVersionBudgetStore store = PendingPlanVersionBudgetStores.newMemoryPendingPlanVersionBudgetStore();
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("code-828", "title-801");
        store.save(item);
        PendingPlanVersionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
