package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTaxLotDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTaxLotDraftStore store = DefaultTaxLotDraftStores.newMemoryDefaultTaxLotDraftStore();
        DefaultTaxLotDraft item = DefaultTaxLotDrafts.newDefaultTaxLotDraft("code-36", "label-103");
        store.save(item);
        DefaultTaxLotDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
