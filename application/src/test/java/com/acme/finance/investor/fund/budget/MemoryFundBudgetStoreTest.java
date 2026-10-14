package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FundBudgetStore store = FundBudgetStores.newMemoryFundBudgetStore();
        FundBudget item = FundBudgets.newFundBudget("code-260", "label-417");
        store.save(item);
        FundBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
