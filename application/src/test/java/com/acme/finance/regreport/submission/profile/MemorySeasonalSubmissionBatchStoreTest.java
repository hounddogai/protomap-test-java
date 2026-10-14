package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalSubmissionBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalSubmissionBatchStore store = SeasonalSubmissionBatchStores.newMemorySeasonalSubmissionBatchStore();
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("code-563", "title-276");
        store.save(item);
        SeasonalSubmissionBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
