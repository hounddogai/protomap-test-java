package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateDraftStore store = TemplateDraftStores.newMemoryTemplateDraftStore();
        TemplateDraft item = TemplateDrafts.newTemplateDraft("code-684", "title-544");
        store.save(item);
        TemplateDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
