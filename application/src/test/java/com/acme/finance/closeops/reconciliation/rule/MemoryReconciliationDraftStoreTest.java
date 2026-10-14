package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationDraftStore store = ReconciliationDraftStores.newMemoryReconciliationDraftStore();
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("code-201", "label-751");
        store.save(item);
        ReconciliationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
