package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionMetricStore store = DistributionMetricStores.newMemoryDistributionMetricStore();
        DistributionMetric item = DistributionMetrics.newDistributionMetric("code-56", "name-962");
        store.save(item);
        DistributionMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
