package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingRatingRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingRatingRequestStore store = PendingRatingRequestStores.newMemoryPendingRatingRequestStore();
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("code-525", "name-358");
        store.save(item);
        PendingRatingRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
