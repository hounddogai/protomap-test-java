package com.acme.finance.leasing.lease.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseBudgetStore store = LeaseBudgetStores.newMemoryLeaseBudgetStore();
        LeaseBudget item = LeaseBudgets.newLeaseBudget("code-855", "title-174");
        store.save(item);
        LeaseBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
