package com.acme.finance.leasing.amortization.amortizationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAmortizationBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAmortizationBudgetStore store = LegacyAmortizationBudgetStores.newMemoryLegacyAmortizationBudgetStore();
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("code-370", "title-490");
        store.save(item);
        LegacyAmortizationBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
