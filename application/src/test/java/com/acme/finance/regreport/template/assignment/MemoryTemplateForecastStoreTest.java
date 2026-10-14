package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateForecastStore store = TemplateForecastStores.newMemoryTemplateForecastStore();
        TemplateForecast item = TemplateForecasts.newTemplateForecast("code-995", "name-804");
        store.save(item);
        TemplateForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
