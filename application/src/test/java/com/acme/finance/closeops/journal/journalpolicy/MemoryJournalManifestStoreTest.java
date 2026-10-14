package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalManifestStore store = JournalManifestStores.newMemoryJournalManifestStore();
        JournalManifest item = JournalManifests.newJournalManifest("code-531", "name-350");
        store.save(item);
        JournalManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
