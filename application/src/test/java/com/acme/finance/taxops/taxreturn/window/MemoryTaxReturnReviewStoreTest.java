package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnReviewStore store = TaxReturnReviewStores.newMemoryTaxReturnReviewStore();
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("code-635", "name-488");
        store.save(item);
        TaxReturnReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
