package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLimitBreachBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLimitBreachBudgetStore store = GlobalLimitBreachBudgetStores.newMemoryGlobalLimitBreachBudgetStore();
        GlobalLimitBreachBudget item = GlobalLimitBreachBudgets.newGlobalLimitBreachBudget("code-342", "name-697");
        store.save(item);
        GlobalLimitBreachBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
