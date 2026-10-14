package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackProvisionForecastStores {
    private FallbackProvisionForecastStores() {}

    public static FallbackProvisionForecastStore newMemoryFallbackProvisionForecastStore() {
        return new MemoryFallbackProvisionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackProvisionForecastStore newCachedFallbackProvisionForecastStore(FallbackProvisionForecastStore inner, int ttl, Clock clock) {
        return new CachedFallbackProvisionForecastStore(
                inner,
                Caches.<FallbackProvisionForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackProvisionForecast> findFallbackProvisionForecasts(FallbackProvisionForecastStore store, FallbackProvisionForecastQuery query) {
        return query.apply(store.list());
    }
}
