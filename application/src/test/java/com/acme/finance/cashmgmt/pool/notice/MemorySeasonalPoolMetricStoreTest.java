package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalPoolMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalPoolMetricStore store = SeasonalPoolMetricStores.newMemorySeasonalPoolMetricStore();
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("code-811", "label-941");
        store.save(item);
        SeasonalPoolMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
