package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedFundMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedFundMetricStore store = BatchedFundMetricStores.newMemoryBatchedFundMetricStore();
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("code-667", "name-338");
        store.save(item);
        BatchedFundMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
