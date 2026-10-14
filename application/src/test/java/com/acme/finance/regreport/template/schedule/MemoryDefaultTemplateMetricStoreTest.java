package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTemplateMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTemplateMetricStore store = DefaultTemplateMetricStores.newMemoryDefaultTemplateMetricStore();
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("code-129", "name-24");
        store.save(item);
        DefaultTemplateMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
