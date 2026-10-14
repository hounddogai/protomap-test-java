package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanAdjustmentStore store = HeadcountPlanAdjustmentStores.newMemoryHeadcountPlanAdjustmentStore();
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("code-141", "title-718");
        store.save(item);
        HeadcountPlanAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
