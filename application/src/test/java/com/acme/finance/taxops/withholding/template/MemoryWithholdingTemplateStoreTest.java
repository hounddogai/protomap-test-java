package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingTemplateStore store = WithholdingTemplateStores.newMemoryWithholdingTemplateStore();
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("code-191", "name-966");
        store.save(item);
        WithholdingTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
