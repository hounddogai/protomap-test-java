package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveExposureMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveExposureMetricStore store = AdaptiveExposureMetricStores.newMemoryAdaptiveExposureMetricStore();
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("code-634", "label-341");
        store.save(item);
        AdaptiveExposureMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
