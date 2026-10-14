package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLeaseBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLeaseBudgetStore store = GlobalLeaseBudgetStores.newMemoryGlobalLeaseBudgetStore();
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("code-558", "label-569");
        store.save(item);
        GlobalLeaseBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
