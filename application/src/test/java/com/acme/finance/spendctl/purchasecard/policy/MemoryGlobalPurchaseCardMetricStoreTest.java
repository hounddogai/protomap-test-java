package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPurchaseCardMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPurchaseCardMetricStore store = GlobalPurchaseCardMetricStores.newMemoryGlobalPurchaseCardMetricStore();
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("code-472", "label-916");
        store.save(item);
        GlobalPurchaseCardMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
