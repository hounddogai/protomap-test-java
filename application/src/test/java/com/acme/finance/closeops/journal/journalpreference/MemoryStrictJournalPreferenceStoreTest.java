package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictJournalPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictJournalPreferenceStore store = StrictJournalPreferenceStores.newMemoryStrictJournalPreferenceStore();
        StrictJournalPreference item = StrictJournalPreferences.newStrictJournalPreference("code-28", "title-707");
        store.save(item);
        StrictJournalPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
