package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ApprovalChainReviewStores {
    private ApprovalChainReviewStores() {}

    public static ApprovalChainReviewStore newMemoryApprovalChainReviewStore() {
        return new MemoryApprovalChainReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ApprovalChainReviewStore newCachedApprovalChainReviewStore(ApprovalChainReviewStore inner, int ttl, Clock clock) {
        return new CachedApprovalChainReviewStore(
                inner,
                Caches.<ApprovalChainReview>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ApprovalChainReview> findApprovalChainReviews(ApprovalChainReviewStore store, ApprovalChainReviewQuery query) {
        return query.apply(store.list());
    }
}
