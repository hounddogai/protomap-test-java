package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalJournalDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalJournalDraftStore store = RegionalJournalDraftStores.newMemoryRegionalJournalDraftStore();
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("code-944", "title-908");
        store.save(item);
        RegionalJournalDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
