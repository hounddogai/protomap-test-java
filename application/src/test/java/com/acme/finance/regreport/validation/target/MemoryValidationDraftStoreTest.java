package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationDraftStore store = ValidationDraftStores.newMemoryValidationDraftStore();
        ValidationDraft item = ValidationDrafts.newValidationDraft("code-931", "name-802");
        store.save(item);
        ValidationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
