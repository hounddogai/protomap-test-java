package com.acme.finance.closeops.journal.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalBatchStore store = JournalBatchStores.newMemoryJournalBatchStore();
        JournalBatch item = JournalBatches.newJournalBatch("code-658", "title-807");
        store.save(item);
        JournalBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
