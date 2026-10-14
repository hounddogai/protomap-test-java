package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallTemplateStore store = CapitalCallTemplateStores.newMemoryCapitalCallTemplateStore();
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("code-911", "label-19");
        store.save(item);
        CapitalCallTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
