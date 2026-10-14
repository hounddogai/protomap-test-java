package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalRightOfUseBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalRightOfUseBudgetStore store = RegionalRightOfUseBudgetStores.newMemoryRegionalRightOfUseBudgetStore();
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("code-78", "name-831");
        store.save(item);
        RegionalRightOfUseBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
