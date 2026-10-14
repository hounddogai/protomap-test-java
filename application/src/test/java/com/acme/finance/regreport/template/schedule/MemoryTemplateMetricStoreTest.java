package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateMetricStore store = TemplateMetricStores.newMemoryTemplateMetricStore();
        TemplateMetric item = TemplateMetrics.newTemplateMetric("code-740", "name-101");
        store.save(item);
        TemplateMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
