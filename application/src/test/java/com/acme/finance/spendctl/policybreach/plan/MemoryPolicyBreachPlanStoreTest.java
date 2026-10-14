package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachPlanStore store = PolicyBreachPlanStores.newMemoryPolicyBreachPlanStore();
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("code-52", "name-76");
        store.save(item);
        PolicyBreachPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
