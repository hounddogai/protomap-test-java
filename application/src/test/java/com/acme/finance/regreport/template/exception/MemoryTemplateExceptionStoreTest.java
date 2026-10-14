package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateExceptionStore store = TemplateExceptionStores.newMemoryTemplateExceptionStore();
        TemplateException item = TemplateExceptions.newTemplateException("code-948", "title-24");
        store.save(item);
        TemplateException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
