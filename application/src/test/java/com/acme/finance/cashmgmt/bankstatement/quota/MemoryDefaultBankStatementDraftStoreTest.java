package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultBankStatementDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultBankStatementDraftStore store = DefaultBankStatementDraftStores.newMemoryDefaultBankStatementDraftStore();
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("code-683", "name-266");
        store.save(item);
        DefaultBankStatementDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
