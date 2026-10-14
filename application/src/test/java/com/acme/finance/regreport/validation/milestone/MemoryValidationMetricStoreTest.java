package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationMetricStore store = ValidationMetricStores.newMemoryValidationMetricStore();
        ValidationMetric item = ValidationMetrics.newValidationMetric("code-330", "title-558");
        store.save(item);
        ValidationMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
