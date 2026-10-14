package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualDriverMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualDriverMetricStore store = ManualDriverMetricStores.newMemoryManualDriverMetricStore();
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("code-157", "label-605");
        store.save(item);
        ManualDriverMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
