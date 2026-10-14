package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingFilingMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingFilingMetricStore store = RollingFilingMetricStores.newMemoryRollingFilingMetricStore();
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("code-918", "name-263");
        store.save(item);
        RollingFilingMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
