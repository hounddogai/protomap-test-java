package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanBudgetStore store = HeadcountPlanBudgetStores.newMemoryHeadcountPlanBudgetStore();
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("code-192", "name-90");
        store.save(item);
        HeadcountPlanBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
