package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionBudgetStore store = PlanVersionBudgetStores.newMemoryPlanVersionBudgetStore();
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("code-370", "name-65");
        store.save(item);
        PlanVersionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
