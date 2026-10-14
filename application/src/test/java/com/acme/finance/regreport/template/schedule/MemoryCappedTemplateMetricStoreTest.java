package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedTemplateMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedTemplateMetricStore store = CappedTemplateMetricStores.newMemoryCappedTemplateMetricStore();
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("code-136", "name-995");
        store.save(item);
        CappedTemplateMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
