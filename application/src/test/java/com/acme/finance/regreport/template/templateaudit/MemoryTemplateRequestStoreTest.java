package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateRequestStore store = TemplateRequestStores.newMemoryTemplateRequestStore();
        TemplateRequest item = TemplateRequests.newTemplateRequest("code-450", "name-243");
        store.save(item);
        TemplateRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
