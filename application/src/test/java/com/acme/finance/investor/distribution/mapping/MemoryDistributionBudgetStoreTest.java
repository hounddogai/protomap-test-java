package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionBudgetStore store = DistributionBudgetStores.newMemoryDistributionBudgetStore();
        DistributionBudget item = DistributionBudgets.newDistributionBudget("code-460", "name-54");
        store.save(item);
        DistributionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
