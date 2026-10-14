package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedJournalPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedJournalPreferenceStore store = WeightedJournalPreferenceStores.newMemoryWeightedJournalPreferenceStore();
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("code-561", "name-60");
        store.save(item);
        WeightedJournalPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
