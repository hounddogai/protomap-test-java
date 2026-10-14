package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateOverrideStore store = TemplateOverrideStores.newMemoryTemplateOverrideStore();
        TemplateOverride item = TemplateOverrides.newTemplateOverride("code-510", "label-24");
        store.save(item);
        TemplateOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
