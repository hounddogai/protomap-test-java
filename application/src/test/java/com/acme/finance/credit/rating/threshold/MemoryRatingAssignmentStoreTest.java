package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingAssignmentStore store = RatingAssignmentStores.newMemoryRatingAssignmentStore();
        RatingAssignment item = RatingAssignments.newRatingAssignment("code-409", "title-628");
        store.save(item);
        RatingAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
