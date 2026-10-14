package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledHeadcountPlanMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledHeadcountPlanMetricStore store = ScheduledHeadcountPlanMetricStores.newMemoryScheduledHeadcountPlanMetricStore();
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("code-683", "name-523");
        store.save(item);
        ScheduledHeadcountPlanMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
