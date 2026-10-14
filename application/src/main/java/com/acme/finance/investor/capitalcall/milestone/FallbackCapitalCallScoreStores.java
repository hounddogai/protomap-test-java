package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCapitalCallScoreStores {
    private FallbackCapitalCallScoreStores() {}

    public static FallbackCapitalCallScoreStore newMemoryFallbackCapitalCallScoreStore() {
        return new MemoryFallbackCapitalCallScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCapitalCallScoreStore newCachedFallbackCapitalCallScoreStore(FallbackCapitalCallScoreStore inner, int ttl, Clock clock) {
        return new CachedFallbackCapitalCallScoreStore(
                inner,
                Caches.<FallbackCapitalCallScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCapitalCallScore> findFallbackCapitalCallScores(FallbackCapitalCallScoreStore store, FallbackCapitalCallScoreQuery query) {
        return query.apply(store.list());
    }
}
