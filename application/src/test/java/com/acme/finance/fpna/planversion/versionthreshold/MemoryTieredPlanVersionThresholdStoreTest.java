package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPlanVersionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPlanVersionThresholdStore store = TieredPlanVersionThresholdStores.newMemoryTieredPlanVersionThresholdStore();
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("code-783", "title-113");
        store.save(item);
        TieredPlanVersionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
