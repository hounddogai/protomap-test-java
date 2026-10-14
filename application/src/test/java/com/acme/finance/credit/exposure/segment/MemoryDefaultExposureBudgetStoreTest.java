package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultExposureBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultExposureBudgetStore store = DefaultExposureBudgetStores.newMemoryDefaultExposureBudgetStore();
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("code-587", "name-696");
        store.save(item);
        DefaultExposureBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
