package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackRightOfUseBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackRightOfUseBudgetStore store = FallbackRightOfUseBudgetStores.newMemoryFallbackRightOfUseBudgetStore();
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("code-267", "label-719");
        store.save(item);
        FallbackRightOfUseBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
