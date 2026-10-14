package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCreditLineBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCreditLineBudgetStore store = DefaultCreditLineBudgetStores.newMemoryDefaultCreditLineBudgetStore();
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("code-438", "name-608");
        store.save(item);
        DefaultCreditLineBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
