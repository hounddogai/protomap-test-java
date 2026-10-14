package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingHeadcountPlanMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingHeadcountPlanMetricStore store = PendingHeadcountPlanMetricStores.newMemoryPendingHeadcountPlanMetricStore();
        PendingHeadcountPlanMetric item = PendingHeadcountPlanMetrics.newPendingHeadcountPlanMetric("code-280", "name-986");
        store.save(item);
        PendingHeadcountPlanMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
