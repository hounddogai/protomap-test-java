package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAmortizationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAmortizationSummaryStore store = BatchedAmortizationSummaryStores.newMemoryBatchedAmortizationSummaryStore();
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("code-410", "label-637");
        store.save(item);
        BatchedAmortizationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
