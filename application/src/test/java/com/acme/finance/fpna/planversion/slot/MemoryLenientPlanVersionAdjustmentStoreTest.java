package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPlanVersionAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPlanVersionAdjustmentStore store = LenientPlanVersionAdjustmentStores.newMemoryLenientPlanVersionAdjustmentStore();
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("code-616", "name-141");
        store.save(item);
        LenientPlanVersionAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
