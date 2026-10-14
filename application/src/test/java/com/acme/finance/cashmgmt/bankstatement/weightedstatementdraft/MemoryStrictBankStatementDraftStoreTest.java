package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictBankStatementDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictBankStatementDraftStore store = StrictBankStatementDraftStores.newMemoryStrictBankStatementDraftStore();
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("code-335", "name-728");
        store.save(item);
        StrictBankStatementDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
