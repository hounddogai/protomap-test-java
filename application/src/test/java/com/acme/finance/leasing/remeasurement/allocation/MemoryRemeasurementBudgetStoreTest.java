package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementBudgetStore store = RemeasurementBudgetStores.newMemoryRemeasurementBudgetStore();
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("code-269", "name-938");
        store.save(item);
        RemeasurementBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
