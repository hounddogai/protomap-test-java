package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        NavBudgetStore store = NavBudgetStores.newMemoryNavBudgetStore();
        NavBudget item = NavBudgets.newNavBudget("code-226", "title-60");
        store.save(item);
        NavBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
