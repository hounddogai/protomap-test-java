package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachBudgetStore store = LimitBreachBudgetStores.newMemoryLimitBreachBudgetStore();
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("code-514", "label-923");
        store.save(item);
        LimitBreachBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
