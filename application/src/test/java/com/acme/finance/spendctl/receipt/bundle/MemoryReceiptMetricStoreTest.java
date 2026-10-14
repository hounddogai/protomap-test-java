package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptMetricStore store = ReceiptMetricStores.newMemoryReceiptMetricStore();
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("code-578", "label-224");
        store.save(item);
        ReceiptMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
