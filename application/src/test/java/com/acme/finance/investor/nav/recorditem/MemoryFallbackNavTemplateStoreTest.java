package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackNavTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackNavTemplateStore store = FallbackNavTemplateStores.newMemoryFallbackNavTemplateStore();
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("code-85", "title-362");
        store.save(item);
        FallbackNavTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
