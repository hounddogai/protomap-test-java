package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnBudgetStore store = TaxReturnBudgetStores.newMemoryTaxReturnBudgetStore();
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("code-904", "title-79");
        store.save(item);
        TaxReturnBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
