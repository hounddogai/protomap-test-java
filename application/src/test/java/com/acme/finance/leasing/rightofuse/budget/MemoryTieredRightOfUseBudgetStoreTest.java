package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredRightOfUseBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredRightOfUseBudgetStore store = TieredRightOfUseBudgetStores.newMemoryTieredRightOfUseBudgetStore();
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("code-905", "title-982");
        store.save(item);
        TieredRightOfUseBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
