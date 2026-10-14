package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanMetricStore store = HeadcountPlanMetricStores.newMemoryHeadcountPlanMetricStore();
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("code-600", "title-76");
        store.save(item);
        HeadcountPlanMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
