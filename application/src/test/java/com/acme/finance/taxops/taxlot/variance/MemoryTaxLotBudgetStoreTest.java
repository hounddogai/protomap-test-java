package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotBudgetStore store = TaxLotBudgetStores.newMemoryTaxLotBudgetStore();
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("code-777", "title-248");
        store.save(item);
        TaxLotBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
