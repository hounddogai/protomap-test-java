package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementPlanStore store = RemeasurementPlanStores.newMemoryRemeasurementPlanStore();
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("code-471", "title-205");
        store.save(item);
        RemeasurementPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
