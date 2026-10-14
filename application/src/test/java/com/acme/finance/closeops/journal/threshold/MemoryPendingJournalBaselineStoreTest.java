package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingJournalBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingJournalBaselineStore store = PendingJournalBaselineStores.newMemoryPendingJournalBaselineStore();
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("code-633", "name-412");
        store.save(item);
        PendingJournalBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
