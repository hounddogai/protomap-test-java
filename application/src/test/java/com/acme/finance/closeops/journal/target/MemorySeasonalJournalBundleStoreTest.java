package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalJournalBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalJournalBundleStore store = SeasonalJournalBundleStores.newMemorySeasonalJournalBundleStore();
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("code-212", "title-177");
        store.save(item);
        SeasonalJournalBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
