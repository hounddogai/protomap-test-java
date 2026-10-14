package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingPlanStore store = WithholdingPlanStores.newMemoryWithholdingPlanStore();
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("code-427", "name-463");
        store.save(item);
        WithholdingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
