package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyJournalDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyJournalDraftStore store = LegacyJournalDraftStores.newMemoryLegacyJournalDraftStore();
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("code-814", "name-715");
        store.save(item);
        LegacyJournalDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
