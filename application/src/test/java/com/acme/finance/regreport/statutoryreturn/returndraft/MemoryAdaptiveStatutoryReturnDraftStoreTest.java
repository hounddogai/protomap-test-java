package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveStatutoryReturnDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveStatutoryReturnDraftStore store = AdaptiveStatutoryReturnDraftStores.newMemoryAdaptiveStatutoryReturnDraftStore();
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("code-250", "label-382");
        store.save(item);
        AdaptiveStatutoryReturnDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
