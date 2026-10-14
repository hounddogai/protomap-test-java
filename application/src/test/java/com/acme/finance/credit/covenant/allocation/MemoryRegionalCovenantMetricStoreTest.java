package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCovenantMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCovenantMetricStore store = RegionalCovenantMetricStores.newMemoryRegionalCovenantMetricStore();
        RegionalCovenantMetric item = RegionalCovenantMetrics.newRegionalCovenantMetric("code-947", "title-696");
        store.save(item);
        RegionalCovenantMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
