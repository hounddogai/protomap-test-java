package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnDraftStore store = TaxReturnDraftStores.newMemoryTaxReturnDraftStore();
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("code-456", "title-79");
        store.save(item);
        TaxReturnDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
