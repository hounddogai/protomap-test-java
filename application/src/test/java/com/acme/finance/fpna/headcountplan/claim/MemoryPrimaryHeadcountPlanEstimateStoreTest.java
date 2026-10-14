package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryHeadcountPlanEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryHeadcountPlanEstimateStore store = PrimaryHeadcountPlanEstimateStores.newMemoryPrimaryHeadcountPlanEstimateStore();
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("code-5", "title-763");
        store.save(item);
        PrimaryHeadcountPlanEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
