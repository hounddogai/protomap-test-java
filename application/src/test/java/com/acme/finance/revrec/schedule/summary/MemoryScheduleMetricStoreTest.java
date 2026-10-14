package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleMetricStore store = ScheduleMetricStores.newMemoryScheduleMetricStore();
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("code-250", "title-994");
        store.save(item);
        ScheduleMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
