package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitForecastStores {
    private SpendLimitForecastStores() {}

    public static SpendLimitForecastStore newMemorySpendLimitForecastStore() {
        return new MemorySpendLimitForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitForecastStore newCachedSpendLimitForecastStore(SpendLimitForecastStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitForecastStore(inner, Caches.<SpendLimitForecast>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SpendLimitForecast> findSpendLimitForecasts(SpendLimitForecastStore store, SpendLimitForecastQuery query) {
        return query.apply(store.list());
    }
}
