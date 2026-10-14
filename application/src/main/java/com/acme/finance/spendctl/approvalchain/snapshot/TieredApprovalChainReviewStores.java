package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredApprovalChainReviewStores {
    private TieredApprovalChainReviewStores() {}

    public static TieredApprovalChainReviewStore newMemoryTieredApprovalChainReviewStore() {
        return new MemoryTieredApprovalChainReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredApprovalChainReviewStore newCachedTieredApprovalChainReviewStore(TieredApprovalChainReviewStore inner, int ttl, Clock clock) {
        return new CachedTieredApprovalChainReviewStore(
                inner,
                Caches.<TieredApprovalChainReview>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredApprovalChainReview> findTieredApprovalChainReviews(TieredApprovalChainReviewStore store, TieredApprovalChainReviewQuery query) {
        return query.apply(store.list());
    }
}
