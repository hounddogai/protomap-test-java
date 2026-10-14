package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastTemplateStore store = ForecastTemplateStores.newMemoryForecastTemplateStore();
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("code-123", "name-477");
        store.save(item);
        ForecastTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
