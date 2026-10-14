package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedBankStatementMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedBankStatementMetricStore store = BatchedBankStatementMetricStores.newMemoryBatchedBankStatementMetricStore();
        BatchedBankStatementMetric item = BatchedBankStatementMetrics.newBatchedBankStatementMetric("code-650", "name-823");
        store.save(item);
        BatchedBankStatementMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
