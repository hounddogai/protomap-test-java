package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackTemplateManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackTemplateManifestStore store = FallbackTemplateManifestStores.newMemoryFallbackTemplateManifestStore();
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("code-561", "label-775");
        store.save(item);
        FallbackTemplateManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
