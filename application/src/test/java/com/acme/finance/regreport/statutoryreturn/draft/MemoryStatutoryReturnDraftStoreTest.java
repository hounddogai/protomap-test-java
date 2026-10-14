package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnDraftStore store = StatutoryReturnDraftStores.newMemoryStatutoryReturnDraftStore();
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("code-496", "label-633");
        store.save(item);
        StatutoryReturnDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
