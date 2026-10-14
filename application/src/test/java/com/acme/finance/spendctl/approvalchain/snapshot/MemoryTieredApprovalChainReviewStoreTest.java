package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredApprovalChainReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredApprovalChainReviewStore store = TieredApprovalChainReviewStores.newMemoryTieredApprovalChainReviewStore();
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("code-551", "label-915");
        store.save(item);
        TieredApprovalChainReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
