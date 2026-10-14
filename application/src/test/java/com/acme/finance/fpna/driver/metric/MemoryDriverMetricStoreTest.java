package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverMetricStore store = DriverMetricStores.newMemoryDriverMetricStore();
        DriverMetric item = DriverMetrics.newDriverMetric("code-403", "title-15");
        store.save(item);
        DriverMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
