package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualBudgetStore store = AccrualBudgetStores.newMemoryAccrualBudgetStore();
        AccrualBudget item = AccrualBudgets.newAccrualBudget("code-674", "label-687");
        store.save(item);
        AccrualBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
