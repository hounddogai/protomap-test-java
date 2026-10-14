package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseBudgetStore store = RightOfUseBudgetStores.newMemoryRightOfUseBudgetStore();
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("code-737", "title-256");
        store.save(item);
        RightOfUseBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
