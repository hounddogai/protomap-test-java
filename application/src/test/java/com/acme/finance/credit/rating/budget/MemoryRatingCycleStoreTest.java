package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingCycleStore store = RatingCycleStores.newMemoryRatingCycleStore();
        RatingCycle item = RatingCycles.newRatingCycle("code-455", "name-624");
        store.save(item);
        RatingCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
