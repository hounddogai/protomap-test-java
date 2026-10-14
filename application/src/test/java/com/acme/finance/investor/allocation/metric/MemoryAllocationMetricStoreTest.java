package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationMetricStore store = AllocationMetricStores.newMemoryAllocationMetricStore();
        AllocationMetric item = AllocationMetrics.newAllocationMetric("code-614", "name-991");
        store.save(item);
        AllocationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
