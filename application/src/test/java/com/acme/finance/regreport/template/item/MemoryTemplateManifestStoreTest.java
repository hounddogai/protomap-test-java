package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateManifestStore store = TemplateManifestStores.newMemoryTemplateManifestStore();
        TemplateManifest item = TemplateManifests.newTemplateManifest("code-760", "title-251");
        store.save(item);
        TemplateManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
