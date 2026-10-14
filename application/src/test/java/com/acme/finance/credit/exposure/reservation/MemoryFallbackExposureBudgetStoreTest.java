package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackExposureBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackExposureBudgetStore store = FallbackExposureBudgetStores.newMemoryFallbackExposureBudgetStore();
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("code-929", "name-153");
        store.save(item);
        FallbackExposureBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
