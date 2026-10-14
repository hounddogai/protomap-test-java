package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingRequestStore store = RatingRequestStores.newMemoryRatingRequestStore();
        RatingRequest item = RatingRequests.newRatingRequest("code-153", "label-789");
        store.save(item);
        RatingRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
