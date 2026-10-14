package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseMetricStore store = PeriodCloseMetricStores.newMemoryPeriodCloseMetricStore();
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("code-541", "name-194");
        store.save(item);
        PeriodCloseMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
