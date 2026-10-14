package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultJournalBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultJournalBundleStore store = DefaultJournalBundleStores.newMemoryDefaultJournalBundleStore();
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("code-206", "title-48");
        store.save(item);
        DefaultJournalBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
