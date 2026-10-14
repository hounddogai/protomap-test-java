package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingMetricStore store = BillingMetricStores.newMemoryBillingMetricStore();
        BillingMetric item = BillingMetrics.newBillingMetric("code-473", "title-29");
        store.save(item);
        BillingMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
