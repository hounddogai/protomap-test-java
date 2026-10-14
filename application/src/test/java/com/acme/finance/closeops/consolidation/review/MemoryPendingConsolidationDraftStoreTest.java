package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingConsolidationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingConsolidationDraftStore store = PendingConsolidationDraftStores.newMemoryPendingConsolidationDraftStore();
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("code-395", "label-879");
        store.save(item);
        PendingConsolidationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
