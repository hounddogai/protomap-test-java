package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureMetricStore store = ExposureMetricStores.newMemoryExposureMetricStore();
        ExposureMetric item = ExposureMetrics.newExposureMetric("code-346", "title-479");
        store.save(item);
        ExposureMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
