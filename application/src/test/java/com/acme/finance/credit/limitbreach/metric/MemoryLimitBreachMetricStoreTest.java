package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachMetricStore store = LimitBreachMetricStores.newMemoryLimitBreachMetricStore();
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("code-714", "name-890");
        store.save(item);
        LimitBreachMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
