package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseReviewStore store = RightOfUseReviewStores.newMemoryRightOfUseReviewStore();
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("code-471", "title-261");
        store.save(item);
        RightOfUseReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
