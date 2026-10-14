package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredWithholdingReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredWithholdingReviewStore store = TieredWithholdingReviewStores.newMemoryTieredWithholdingReviewStore();
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("code-850", "name-645");
        store.save(item);
        TieredWithholdingReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
