package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCapitalCallMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCapitalCallMetricStore store = AdaptiveCapitalCallMetricStores.newMemoryAdaptiveCapitalCallMetricStore();
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("code-353", "title-325");
        store.save(item);
        AdaptiveCapitalCallMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
