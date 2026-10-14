package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallDraftStore store = CapitalCallDraftStores.newMemoryCapitalCallDraftStore();
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("code-222", "name-784");
        store.save(item);
        CapitalCallDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
