package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationPlanStore store = ConsolidationPlanStores.newMemoryConsolidationPlanStore();
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("code-721", "title-698");
        store.save(item);
        ConsolidationPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
