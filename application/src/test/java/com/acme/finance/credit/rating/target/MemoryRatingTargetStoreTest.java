package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingTargetStore store = RatingTargetStores.newMemoryRatingTargetStore();
        RatingTarget item = RatingTargets.newRatingTarget("code-200", "label-991");
        store.save(item);
        RatingTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
