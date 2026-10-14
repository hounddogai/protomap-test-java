package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingFilingDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingFilingDraftStore store = PendingFilingDraftStores.newMemoryPendingFilingDraftStore();
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("code-356", "label-224");
        store.save(item);
        PendingFilingDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
