package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantBudgetStore store = CovenantBudgetStores.newMemoryCovenantBudgetStore();
        CovenantBudget item = CovenantBudgets.newCovenantBudget("code-655", "title-723");
        store.save(item);
        CovenantBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
