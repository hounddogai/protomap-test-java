package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainReviewStore store = ApprovalChainReviewStores.newMemoryApprovalChainReviewStore();
        ApprovalChainReview item = ApprovalChainReviews.newApprovalChainReview("code-593", "title-300");
        store.save(item);
        ApprovalChainReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
