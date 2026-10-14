package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineBudgetStore store = CreditLineBudgetStores.newMemoryCreditLineBudgetStore();
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("code-527", "title-115");
        store.save(item);
        CreditLineBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
