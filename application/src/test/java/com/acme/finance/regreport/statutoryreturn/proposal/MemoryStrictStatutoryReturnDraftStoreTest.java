package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictStatutoryReturnDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictStatutoryReturnDraftStore store = StrictStatutoryReturnDraftStores.newMemoryStrictStatutoryReturnDraftStore();
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("code-289", "name-416");
        store.save(item);
        StrictStatutoryReturnDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
