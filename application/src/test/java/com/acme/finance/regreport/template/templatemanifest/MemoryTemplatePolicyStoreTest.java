package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplatePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplatePolicyStore store = TemplatePolicyStores.newMemoryTemplatePolicyStore();
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("code-50", "name-594");
        store.save(item);
        TemplatePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
