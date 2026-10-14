package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateWindowStore store = TemplateWindowStores.newMemoryTemplateWindowStore();
        TemplateWindow item = TemplateWindows.newTemplateWindow("code-543", "label-889");
        store.save(item);
        TemplateWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
