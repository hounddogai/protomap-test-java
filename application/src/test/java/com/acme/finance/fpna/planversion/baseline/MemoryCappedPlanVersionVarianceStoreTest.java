package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPlanVersionVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPlanVersionVarianceStore store = CappedPlanVersionVarianceStores.newMemoryCappedPlanVersionVarianceStore();
        CappedPlanVersionVariance item = CappedPlanVersionVariances.newCappedPlanVersionVariance("code-13", "label-877");
        store.save(item);
        CappedPlanVersionVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
