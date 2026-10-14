package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalAmortizationBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalAmortizationBudgetStore store = SeasonalAmortizationBudgetStores.newMemorySeasonalAmortizationBudgetStore();
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("code-903", "title-958");
        store.save(item);
        SeasonalAmortizationBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
