package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictRemeasurementBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictRemeasurementBudgetStore store = StrictRemeasurementBudgetStores.newMemoryStrictRemeasurementBudgetStore();
        StrictRemeasurementBudget item = StrictRemeasurementBudgets.newStrictRemeasurementBudget("code-602", "name-325");
        store.save(item);
        StrictRemeasurementBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
