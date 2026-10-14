package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingPlanStore store = FilingPlanStores.newMemoryFilingPlanStore();
        FilingPlan item = FilingPlans.newFilingPlan("code-640", "label-230");
        store.save(item);
        FilingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
