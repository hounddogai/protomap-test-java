package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackTaxLotBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackTaxLotBudgetStore store = FallbackTaxLotBudgetStores.newMemoryFallbackTaxLotBudgetStore();
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("code-693", "label-36");
        store.save(item);
        FallbackTaxLotBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
