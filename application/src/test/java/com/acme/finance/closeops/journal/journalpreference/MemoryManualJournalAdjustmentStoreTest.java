package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualJournalAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualJournalAdjustmentStore store = ManualJournalAdjustmentStores.newMemoryManualJournalAdjustmentStore();
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("code-543", "name-666");
        store.save(item);
        ManualJournalAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
