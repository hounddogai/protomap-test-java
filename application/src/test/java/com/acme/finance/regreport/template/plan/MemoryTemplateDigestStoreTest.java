package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateDigestStore store = TemplateDigestStores.newMemoryTemplateDigestStore();
        TemplateDigest item = TemplateDigests.newTemplateDigest("code-294", "name-112");
        store.save(item);
        TemplateDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
