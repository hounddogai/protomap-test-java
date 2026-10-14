package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalClaimStore store = JournalClaimStores.newMemoryJournalClaimStore();
        JournalClaim item = JournalClaims.newJournalClaim("code-171", "label-213");
        store.save(item);
        JournalClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
