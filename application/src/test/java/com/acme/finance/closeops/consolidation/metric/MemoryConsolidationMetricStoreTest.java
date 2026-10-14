package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationMetricStore store = ConsolidationMetricStores.newMemoryConsolidationMetricStore();
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("code-194", "title-324");
        store.save(item);
        ConsolidationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
