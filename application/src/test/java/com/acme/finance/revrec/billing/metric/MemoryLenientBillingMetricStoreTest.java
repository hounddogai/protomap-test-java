package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientBillingMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientBillingMetricStore store = LenientBillingMetricStores.newMemoryLenientBillingMetricStore();
        LenientBillingMetric item = LenientBillingMetrics.newLenientBillingMetric("code-977", "label-233");
        store.save(item);
        LenientBillingMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
