package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientJournalThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientJournalThresholdStore store = LenientJournalThresholdStores.newMemoryLenientJournalThresholdStore();
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("code-513", "title-348");
        store.save(item);
        LenientJournalThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
