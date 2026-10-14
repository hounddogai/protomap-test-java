package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalAllocationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalAllocationMetricStore store = RegionalAllocationMetricStores.newMemoryRegionalAllocationMetricStore();
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("code-738", "title-418");
        store.save(item);
        RegionalAllocationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
