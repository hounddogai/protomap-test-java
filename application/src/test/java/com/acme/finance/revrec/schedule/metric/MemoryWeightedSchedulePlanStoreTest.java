package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedSchedulePlanStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedSchedulePlanStore store = WeightedSchedulePlanStores.newMemoryWeightedSchedulePlanStore();
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("code-423", "title-68");
        store.save(item);
        WeightedSchedulePlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
