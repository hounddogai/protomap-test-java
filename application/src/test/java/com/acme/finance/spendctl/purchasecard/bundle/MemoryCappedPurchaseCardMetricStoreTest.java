package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPurchaseCardMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPurchaseCardMetricStore store = CappedPurchaseCardMetricStores.newMemoryCappedPurchaseCardMetricStore();
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("code-940", "title-512");
        store.save(item);
        CappedPurchaseCardMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
