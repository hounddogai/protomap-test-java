package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedValidationTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedValidationTemplateStore store = WeightedValidationTemplateStores.newMemoryWeightedValidationTemplateStore();
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("code-577", "title-775");
        store.save(item);
        WeightedValidationTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
