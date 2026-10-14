package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionForecastStores {
    private ProvisionForecastStores() {}

    public static ProvisionForecastStore newMemoryProvisionForecastStore() {
        return new MemoryProvisionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionForecastStore newCachedProvisionForecastStore(ProvisionForecastStore inner, int ttl, Clock clock) {
        return new CachedProvisionForecastStore(inner, Caches.<ProvisionForecast>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionForecast> findProvisionForecasts(ProvisionForecastStore store, ProvisionForecastQuery query) {
        return query.apply(store.list());
    }
}
