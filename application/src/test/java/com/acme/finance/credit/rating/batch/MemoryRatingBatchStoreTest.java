package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingBatchStore store = RatingBatchStores.newMemoryRatingBatchStore();
        RatingBatch item = RatingBatches.newRatingBatch("code-165", "label-776");
        store.save(item);
        RatingBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
