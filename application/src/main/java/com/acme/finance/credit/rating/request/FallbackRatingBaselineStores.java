package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRatingBaselineStores {
    private FallbackRatingBaselineStores() {}

    public static FallbackRatingBaselineStore newMemoryFallbackRatingBaselineStore() {
        return new MemoryFallbackRatingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRatingBaselineStore newCachedFallbackRatingBaselineStore(FallbackRatingBaselineStore inner, int ttl, Clock clock) {
        return new CachedFallbackRatingBaselineStore(
                inner,
                Caches.<FallbackRatingBaseline>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRatingBaseline> findFallbackRatingBaselines(FallbackRatingBaselineStore store, FallbackRatingBaselineQuery query) {
        return query.apply(store.list());
    }
}
