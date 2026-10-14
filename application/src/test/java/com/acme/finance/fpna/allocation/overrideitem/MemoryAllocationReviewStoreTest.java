package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationReviewStore store = AllocationReviewStores.newMemoryAllocationReviewStore();
        AllocationReview item = AllocationReviews.newAllocationReview("code-458", "title-916");
        store.save(item);
        AllocationReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
