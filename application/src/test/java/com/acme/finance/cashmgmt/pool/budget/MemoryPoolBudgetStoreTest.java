package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolBudgetStore store = PoolBudgetStores.newMemoryPoolBudgetStore();
        PoolBudget item = PoolBudgets.newPoolBudget("code-787", "label-382");
        store.save(item);
        PoolBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
