package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateCycleStore store = TemplateCycleStores.newMemoryTemplateCycleStore();
        TemplateCycle item = TemplateCycles.newTemplateCycle("code-759", "title-607");
        store.save(item);
        TemplateCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
