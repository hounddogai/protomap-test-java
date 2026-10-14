package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionTierStore store = PlanVersionTierStores.newMemoryPlanVersionTierStore();
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("code-148", "label-474");
        store.save(item);
        PlanVersionTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
