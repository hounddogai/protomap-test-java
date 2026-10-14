package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateEntryStore store = TemplateEntryStores.newMemoryTemplateEntryStore();
        TemplateEntry item = TemplateEntries.newTemplateEntry("code-617", "label-870");
        store.save(item);
        TemplateEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
