package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackHeadcountPlanBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackHeadcountPlanBudgetStore store = FallbackHeadcountPlanBudgetStores.newMemoryFallbackHeadcountPlanBudgetStore();
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("code-193", "title-583");
        store.save(item);
        FallbackHeadcountPlanBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
