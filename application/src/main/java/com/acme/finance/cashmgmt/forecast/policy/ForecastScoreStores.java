package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastScoreStores {
    private ForecastScoreStores() {}

    public static ForecastScoreStore newMemoryForecastScoreStore() {
        return new MemoryForecastScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastScoreStore newCachedForecastScoreStore(ForecastScoreStore inner, int ttl, Clock clock) {
        return new CachedForecastScoreStore(inner, Caches.<ForecastScore>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ForecastScore> findForecastScores(ForecastScoreStore store, ForecastScoreQuery query) {
        return query.apply(store.list());
    }
}
