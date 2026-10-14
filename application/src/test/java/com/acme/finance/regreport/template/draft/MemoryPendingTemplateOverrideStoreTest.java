package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTemplateOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTemplateOverrideStore store = PendingTemplateOverrideStores.newMemoryPendingTemplateOverrideStore();
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("code-931", "title-403");
        store.save(item);
        PendingTemplateOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
