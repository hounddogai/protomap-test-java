package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationTemplateStore store = PerformanceObligationTemplateStores.newMemoryPerformanceObligationTemplateStore();
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("code-311", "label-660");
        store.save(item);
        PerformanceObligationTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
