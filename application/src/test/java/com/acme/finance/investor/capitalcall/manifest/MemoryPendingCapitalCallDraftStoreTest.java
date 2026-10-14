package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCapitalCallDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCapitalCallDraftStore store = PendingCapitalCallDraftStores.newMemoryPendingCapitalCallDraftStore();
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("code-455", "label-636");
        store.save(item);
        PendingCapitalCallDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
