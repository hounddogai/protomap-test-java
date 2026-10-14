package com.acme.finance.cashmgmt.cashposition.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionMetricStore store = CashPositionMetricStores.newMemoryCashPositionMetricStore();
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("code-12", "name-926");
        store.save(item);
        CashPositionMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
