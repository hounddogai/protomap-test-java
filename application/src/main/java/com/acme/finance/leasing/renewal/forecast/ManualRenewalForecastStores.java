package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRenewalForecastStores {
    private ManualRenewalForecastStores() {}

    public static ManualRenewalForecastStore newMemoryManualRenewalForecastStore() {
        return new MemoryManualRenewalForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRenewalForecastStore newCachedManualRenewalForecastStore(ManualRenewalForecastStore inner, int ttl, Clock clock) {
        return new CachedManualRenewalForecastStore(
                inner,
                Caches.<ManualRenewalForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualRenewalForecast> findManualRenewalForecasts(ManualRenewalForecastStore store, ManualRenewalForecastQuery query) {
        return query.apply(store.list());
    }
}
