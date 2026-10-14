package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientTaxReturnDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientTaxReturnDraftStore store = LenientTaxReturnDraftStores.newMemoryLenientTaxReturnDraftStore();
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("code-195", "label-796");
        store.save(item);
        LenientTaxReturnDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
