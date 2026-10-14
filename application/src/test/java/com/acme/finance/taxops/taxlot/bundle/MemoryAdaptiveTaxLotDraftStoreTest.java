package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveTaxLotDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveTaxLotDraftStore store = AdaptiveTaxLotDraftStores.newMemoryAdaptiveTaxLotDraftStore();
        AdaptiveTaxLotDraft item = AdaptiveTaxLotDrafts.newAdaptiveTaxLotDraft("code-767", "title-957");
        store.save(item);
        AdaptiveTaxLotDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
