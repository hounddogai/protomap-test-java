package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralMetricStore store = DeferralMetricStores.newMemoryDeferralMetricStore();
        DeferralMetric item = DeferralMetrics.newDeferralMetric("code-506", "title-171");
        store.save(item);
        DeferralMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
