package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictReconciliationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictReconciliationDraftStore store = StrictReconciliationDraftStores.newMemoryStrictReconciliationDraftStore();
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("code-391", "title-144");
        store.save(item);
        StrictReconciliationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
