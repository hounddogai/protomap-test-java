package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        NavDraftStore store = NavDraftStores.newMemoryNavDraftStore();
        NavDraft item = NavDrafts.newNavDraft("code-515", "label-685");
        store.save(item);
        NavDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
