package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionDraftStore store = CashPositionDraftStores.newMemoryCashPositionDraftStore();
        CashPositionDraft item = CashPositionDrafts.newCashPositionDraft("code-430", "title-998");
        store.save(item);
        CashPositionDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
