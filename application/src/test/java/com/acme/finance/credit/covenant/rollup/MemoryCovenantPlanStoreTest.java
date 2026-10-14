package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantPlanStore store = CovenantPlanStores.newMemoryCovenantPlanStore();
        CovenantPlan item = CovenantPlans.newCovenantPlan("code-101", "name-308");
        store.save(item);
        CovenantPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
