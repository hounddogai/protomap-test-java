package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationBudgetStore store = AmortizationBudgetStores.newMemoryAmortizationBudgetStore();
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("code-22", "name-54");
        store.save(item);
        AmortizationBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
