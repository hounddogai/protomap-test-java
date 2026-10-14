package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingThresholdStore store = RatingThresholdStores.newMemoryRatingThresholdStore();
        RatingThreshold item = RatingThresholds.newRatingThreshold("code-901", "name-700");
        store.save(item);
        RatingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
