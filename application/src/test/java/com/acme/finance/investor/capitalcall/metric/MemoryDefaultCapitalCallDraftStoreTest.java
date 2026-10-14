package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCapitalCallDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCapitalCallDraftStore store = DefaultCapitalCallDraftStores.newMemoryDefaultCapitalCallDraftStore();
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("code-250", "name-667");
        store.save(item);
        DefaultCapitalCallDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
