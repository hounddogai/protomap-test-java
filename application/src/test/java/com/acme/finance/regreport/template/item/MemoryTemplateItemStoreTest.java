package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateItemStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateItemStore store = TemplateItemStores.newMemoryTemplateItemStore();
        TemplateItem item = TemplateItems.newTemplateItem("code-765", "label-362");
        store.save(item);
        TemplateItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
