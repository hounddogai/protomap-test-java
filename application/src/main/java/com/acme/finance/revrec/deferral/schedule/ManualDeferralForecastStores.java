package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualDeferralForecastStores {
    private ManualDeferralForecastStores() {}

    public static ManualDeferralForecastStore newMemoryManualDeferralForecastStore() {
        return new MemoryManualDeferralForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualDeferralForecastStore newCachedManualDeferralForecastStore(ManualDeferralForecastStore inner, int ttl, Clock clock) {
        return new CachedManualDeferralForecastStore(
                inner,
                Caches.<ManualDeferralForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualDeferralForecast> findManualDeferralForecasts(ManualDeferralForecastStore store, ManualDeferralForecastQuery query) {
        return query.apply(store.list());
    }
}
