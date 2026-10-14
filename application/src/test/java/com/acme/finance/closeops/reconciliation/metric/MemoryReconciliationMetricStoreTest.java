package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationMetricStore store = ReconciliationMetricStores.newMemoryReconciliationMetricStore();
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("code-229", "label-897");
        store.save(item);
        ReconciliationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
