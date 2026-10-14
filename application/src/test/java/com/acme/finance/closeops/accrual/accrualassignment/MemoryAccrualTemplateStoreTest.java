package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualTemplateStore store = AccrualTemplateStores.newMemoryAccrualTemplateStore();
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("code-732", "name-309");
        store.save(item);
        AccrualTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
