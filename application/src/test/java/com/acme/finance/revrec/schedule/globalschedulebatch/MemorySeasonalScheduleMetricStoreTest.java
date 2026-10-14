package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalScheduleMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalScheduleMetricStore store = SeasonalScheduleMetricStores.newMemorySeasonalScheduleMetricStore();
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("code-320", "name-633");
        store.save(item);
        SeasonalScheduleMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
