package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyTaxReturnReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyTaxReturnReviewStore store = LegacyTaxReturnReviewStores.newMemoryLegacyTaxReturnReviewStore();
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("code-137", "label-257");
        store.save(item);
        LegacyTaxReturnReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
