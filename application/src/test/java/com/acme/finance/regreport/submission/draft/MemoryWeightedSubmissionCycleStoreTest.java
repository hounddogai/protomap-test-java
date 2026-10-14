package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedSubmissionCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedSubmissionCycleStore store = WeightedSubmissionCycleStores.newMemoryWeightedSubmissionCycleStore();
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("code-957", "title-279");
        store.save(item);
        WeightedSubmissionCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
