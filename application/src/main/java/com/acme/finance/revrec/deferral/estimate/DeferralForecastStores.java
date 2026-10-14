package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralForecastStores {
    private DeferralForecastStores() {}

    public static DeferralForecastStore newMemoryDeferralForecastStore() {
        return new MemoryDeferralForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralForecastStore newCachedDeferralForecastStore(DeferralForecastStore inner, int ttl, Clock clock) {
        return new CachedDeferralForecastStore(inner, Caches.<DeferralForecast>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DeferralForecast> findDeferralForecasts(DeferralForecastStore store, DeferralForecastQuery query) {
        return query.apply(store.list());
    }
}
