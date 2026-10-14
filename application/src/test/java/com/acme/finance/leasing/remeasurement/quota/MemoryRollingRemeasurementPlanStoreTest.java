package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRemeasurementPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRemeasurementPlanStore store = RollingRemeasurementPlanStores.newMemoryRollingRemeasurementPlanStore();
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("code-348", "title-852");
        store.save(item);
        RollingRemeasurementPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
