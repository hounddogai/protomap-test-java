package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationReviewStore store = ConsolidationReviewStores.newMemoryConsolidationReviewStore();
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("code-137", "name-968");
        store.save(item);
        ConsolidationReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
