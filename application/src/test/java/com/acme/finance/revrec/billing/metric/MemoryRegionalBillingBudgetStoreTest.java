package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalBillingBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalBillingBudgetStore store = RegionalBillingBudgetStores.newMemoryRegionalBillingBudgetStore();
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("code-815", "title-394");
        store.save(item);
        RegionalBillingBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
