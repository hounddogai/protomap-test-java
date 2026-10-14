package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPoolBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPoolBudgetStore store = TieredPoolBudgetStores.newMemoryTieredPoolBudgetStore();
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("code-210", "title-60");
        store.save(item);
        TieredPoolBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
