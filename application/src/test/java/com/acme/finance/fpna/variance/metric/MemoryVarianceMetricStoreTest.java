package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceMetricStore store = VarianceMetricStores.newMemoryVarianceMetricStore();
        VarianceMetric item = VarianceMetrics.newVarianceMetric("code-24", "label-724");
        store.save(item);
        VarianceMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
