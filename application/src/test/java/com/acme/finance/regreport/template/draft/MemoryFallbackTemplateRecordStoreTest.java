package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackTemplateRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackTemplateRecordStore store = FallbackTemplateRecordStores.newMemoryFallbackTemplateRecordStore();
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("code-645", "name-668");
        store.save(item);
        FallbackTemplateRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
