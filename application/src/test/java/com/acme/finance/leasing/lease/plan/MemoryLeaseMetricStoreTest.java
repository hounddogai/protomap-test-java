package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseMetricStore store = LeaseMetricStores.newMemoryLeaseMetricStore();
        LeaseMetric item = LeaseMetrics.newLeaseMetric("code-517", "title-382");
        store.save(item);
        LeaseMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
