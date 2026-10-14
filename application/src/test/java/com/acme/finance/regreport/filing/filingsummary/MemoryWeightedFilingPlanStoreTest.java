package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedFilingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedFilingPlanStore store = WeightedFilingPlanStores.newMemoryWeightedFilingPlanStore();
        WeightedFilingPlan item = WeightedFilingPlans.newWeightedFilingPlan("code-933", "title-550");
        store.save(item);
        WeightedFilingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
