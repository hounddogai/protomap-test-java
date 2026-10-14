package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationPlanStore store = EliminationPlanStores.newMemoryEliminationPlanStore();
        EliminationPlan item = EliminationPlans.newEliminationPlan("code-985", "name-612");
        store.save(item);
        EliminationPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
