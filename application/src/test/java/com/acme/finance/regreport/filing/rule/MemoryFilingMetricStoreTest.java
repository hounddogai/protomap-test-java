package com.acme.finance.regreport.filing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingMetricStore store = FilingMetricStores.newMemoryFilingMetricStore();
        FilingMetric item = FilingMetrics.newFilingMetric("code-881", "title-156");
        store.save(item);
        FilingMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
