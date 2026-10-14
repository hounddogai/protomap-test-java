package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalDistributionBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalDistributionBudgetStore store = SeasonalDistributionBudgetStores.newMemorySeasonalDistributionBudgetStore();
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("code-573", "title-396");
        store.save(item);
        SeasonalDistributionBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
