package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingProvisionMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingProvisionMetricStore store = PendingProvisionMetricStores.newMemoryPendingProvisionMetricStore();
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("code-959", "name-208");
        store.save(item);
        PendingProvisionMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
