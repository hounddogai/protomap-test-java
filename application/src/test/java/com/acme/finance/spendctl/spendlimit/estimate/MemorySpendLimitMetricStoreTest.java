package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitMetricStore store = SpendLimitMetricStores.newMemorySpendLimitMetricStore();
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("code-674", "title-912");
        store.save(item);
        SpendLimitMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
