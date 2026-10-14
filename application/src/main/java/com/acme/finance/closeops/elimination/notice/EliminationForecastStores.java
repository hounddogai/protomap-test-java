package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationForecastStores {
    private EliminationForecastStores() {}

    public static EliminationForecastStore newMemoryEliminationForecastStore() {
        return new MemoryEliminationForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationForecastStore newCachedEliminationForecastStore(EliminationForecastStore inner, int ttl, Clock clock) {
        return new CachedEliminationForecastStore(inner, Caches.<EliminationForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<EliminationForecast> findEliminationForecasts(EliminationForecastStore store, EliminationForecastQuery query) {
        return query.apply(store.list());
    }
}
