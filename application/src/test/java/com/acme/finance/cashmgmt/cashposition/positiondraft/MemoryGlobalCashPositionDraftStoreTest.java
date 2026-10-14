package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCashPositionDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCashPositionDraftStore store = GlobalCashPositionDraftStores.newMemoryGlobalCashPositionDraftStore();
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("code-157", "label-127");
        store.save(item);
        GlobalCashPositionDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
