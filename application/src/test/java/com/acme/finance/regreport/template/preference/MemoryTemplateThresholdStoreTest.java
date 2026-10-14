package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateThresholdStore store = TemplateThresholdStores.newMemoryTemplateThresholdStore();
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("code-799", "name-46");
        store.save(item);
        TemplateThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
