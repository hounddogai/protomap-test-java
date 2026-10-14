package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveHeadcountPlanAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveHeadcountPlanAdjustmentStore store = AdaptiveHeadcountPlanAdjustmentStores.newMemoryAdaptiveHeadcountPlanAdjustmentStore();
        AdaptiveHeadcountPlanAdjustment item = AdaptiveHeadcountPlanAdjustments.newAdaptiveHeadcountPlanAdjustment("code-97", "name-887");
        store.save(item);
        AdaptiveHeadcountPlanAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
