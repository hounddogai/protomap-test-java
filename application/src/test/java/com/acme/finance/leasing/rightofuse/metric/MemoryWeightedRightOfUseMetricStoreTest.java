package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRightOfUseMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRightOfUseMetricStore store = WeightedRightOfUseMetricStores.newMemoryWeightedRightOfUseMetricStore();
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("code-17", "label-14");
        store.save(item);
        WeightedRightOfUseMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
