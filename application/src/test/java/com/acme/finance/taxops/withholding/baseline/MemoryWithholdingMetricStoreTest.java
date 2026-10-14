package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingMetricStore store = WithholdingMetricStores.newMemoryWithholdingMetricStore();
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("code-196", "name-983");
        store.save(item);
        WithholdingMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
