package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackValidationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackValidationDraftStore store = FallbackValidationDraftStores.newMemoryFallbackValidationDraftStore();
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("code-913", "label-78");
        store.save(item);
        FallbackValidationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
