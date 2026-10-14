package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingBudgetStore store = FilingBudgetStores.newMemoryFilingBudgetStore();
        FilingBudget item = FilingBudgets.newFilingBudget("code-192", "title-477");
        store.save(item);
        FilingBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
