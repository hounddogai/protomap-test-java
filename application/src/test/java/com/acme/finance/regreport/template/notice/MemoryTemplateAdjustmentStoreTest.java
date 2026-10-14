package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateAdjustmentStore store = TemplateAdjustmentStores.newMemoryTemplateAdjustmentStore();
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("code-126", "name-674");
        store.save(item);
        TemplateAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
