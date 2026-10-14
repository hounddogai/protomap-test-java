package com.acme.finance.cashmgmt.bankstatement.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedBankStatementDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedBankStatementDraftStore store = CappedBankStatementDraftStores.newMemoryCappedBankStatementDraftStore();
        CappedBankStatementDraft item = CappedBankStatementDrafts.newCappedBankStatementDraft("code-871", "label-74");
        store.save(item);
        CappedBankStatementDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
