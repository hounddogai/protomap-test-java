package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePeriodCloseScoreStores {
    private AdaptivePeriodCloseScoreStores() {}

    public static AdaptivePeriodCloseScoreStore newMemoryAdaptivePeriodCloseScoreStore() {
        return new MemoryAdaptivePeriodCloseScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePeriodCloseScoreStore newCachedAdaptivePeriodCloseScoreStore(AdaptivePeriodCloseScoreStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePeriodCloseScoreStore(
                inner,
                Caches.<AdaptivePeriodCloseScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePeriodCloseScore> findAdaptivePeriodCloseScores(AdaptivePeriodCloseScoreStore store, AdaptivePeriodCloseScoreQuery query) {
        return query.apply(store.list());
    }
}
