package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateBatchStore store = TemplateBatchStores.newMemoryTemplateBatchStore();
        TemplateBatch item = TemplateBatches.newTemplateBatch("code-840", "label-678");
        store.save(item);
        TemplateBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
