package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalBaselineStore store = JournalBaselineStores.newMemoryJournalBaselineStore();
        JournalBaseline item = JournalBaselines.newJournalBaseline("code-384", "name-21");
        store.save(item);
        JournalBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
