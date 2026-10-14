package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationDraftStore store = EliminationDraftStores.newMemoryEliminationDraftStore();
        EliminationDraft item = EliminationDrafts.newEliminationDraft("code-703", "title-54");
        store.save(item);
        EliminationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
