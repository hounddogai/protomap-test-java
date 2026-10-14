package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedEliminationPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedEliminationPlanStore store = CappedEliminationPlanStores.newMemoryCappedEliminationPlanStore();
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("code-250", "name-215");
        store.save(item);
        CappedEliminationPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
