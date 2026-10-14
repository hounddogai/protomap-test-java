package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualTemplateItemStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualTemplateItemStore store = ManualTemplateItemStores.newMemoryManualTemplateItemStore();
        ManualTemplateItem item = ManualTemplateItems.newManualTemplateItem("code-619", "label-241");
        store.save(item);
        ManualTemplateItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
