package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackReconciliationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackReconciliationDraftStore store = FallbackReconciliationDraftStores.newMemoryFallbackReconciliationDraftStore();
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("code-619", "label-441");
        store.save(item);
        FallbackReconciliationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
