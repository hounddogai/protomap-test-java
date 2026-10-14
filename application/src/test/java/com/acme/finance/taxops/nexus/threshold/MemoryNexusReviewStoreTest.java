package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusReviewStore store = NexusReviewStores.newMemoryNexusReviewStore();
        NexusReview item = NexusReviews.newNexusReview("code-181", "name-346");
        store.save(item);
        NexusReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
