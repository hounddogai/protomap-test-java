package com.acme.finance.spendctl.policybreach.breachmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachBudgetStore store = PolicyBreachBudgetStores.newMemoryPolicyBreachBudgetStore();
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("code-316", "name-241");
        store.save(item);
        PolicyBreachBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
