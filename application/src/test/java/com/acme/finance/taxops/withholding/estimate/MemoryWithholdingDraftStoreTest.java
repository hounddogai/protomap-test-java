package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingDraftStore store = WithholdingDraftStores.newMemoryWithholdingDraftStore();
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("code-946", "title-20");
        store.save(item);
        WithholdingDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
