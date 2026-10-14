package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredDistributionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredDistributionBudgetStore store = TieredDistributionBudgetStores.newMemoryTieredDistributionBudgetStore();
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("code-925", "name-422");
        store.save(item);
        TieredDistributionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
