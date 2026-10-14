package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPlanVersionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPlanVersionThresholdStore store = GlobalPlanVersionThresholdStores.newMemoryGlobalPlanVersionThresholdStore();
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("code-394", "title-237");
        store.save(item);
        GlobalPlanVersionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
