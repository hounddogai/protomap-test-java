package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingExposureBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingExposureBudgetStore store = PendingExposureBudgetStores.newMemoryPendingExposureBudgetStore();
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("code-241", "title-558");
        store.save(item);
        PendingExposureBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
