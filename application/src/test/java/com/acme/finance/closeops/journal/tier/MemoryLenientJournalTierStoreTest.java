package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientJournalTierStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientJournalTierStore store = LenientJournalTierStores.newMemoryLenientJournalTierStore();
        LenientJournalTier item = LenientJournalTiers.newLenientJournalTier("code-882", "label-402");
        store.save(item);
        LenientJournalTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
