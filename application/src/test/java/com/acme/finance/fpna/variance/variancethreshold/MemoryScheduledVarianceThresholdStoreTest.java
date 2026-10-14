package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledVarianceThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledVarianceThresholdStore store = ScheduledVarianceThresholdStores.newMemoryScheduledVarianceThresholdStore();
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("code-28", "label-944");
        store.save(item);
        ScheduledVarianceThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
