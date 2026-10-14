package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredDeferralForecastStores {
    private TieredDeferralForecastStores() {}

    public static TieredDeferralForecastStore newMemoryTieredDeferralForecastStore() {
        return new MemoryTieredDeferralForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredDeferralForecastStore newCachedTieredDeferralForecastStore(TieredDeferralForecastStore inner, int ttl, Clock clock) {
        return new CachedTieredDeferralForecastStore(
                inner,
                Caches.<TieredDeferralForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredDeferralForecast> findTieredDeferralForecasts(TieredDeferralForecastStore store, TieredDeferralForecastQuery query) {
        return query.apply(store.list());
    }
}
