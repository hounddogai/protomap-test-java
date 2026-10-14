package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredWithholdingReviewStores {
    private TieredWithholdingReviewStores() {}

    public static TieredWithholdingReviewStore newMemoryTieredWithholdingReviewStore() {
        return new MemoryTieredWithholdingReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredWithholdingReviewStore newCachedTieredWithholdingReviewStore(TieredWithholdingReviewStore inner, int ttl, Clock clock) {
        return new CachedTieredWithholdingReviewStore(
                inner,
                Caches.<TieredWithholdingReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredWithholdingReview> findTieredWithholdingReviews(TieredWithholdingReviewStore store, TieredWithholdingReviewQuery query) {
        return query.apply(store.list());
    }
}
