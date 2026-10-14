package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationMetricStore store = PerformanceObligationMetricStores.newMemoryPerformanceObligationMetricStore();
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("code-703", "title-43");
        store.save(item);
        PerformanceObligationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
