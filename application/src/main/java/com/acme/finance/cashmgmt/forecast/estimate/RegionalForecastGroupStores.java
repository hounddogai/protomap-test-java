package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalForecastGroupStores {
    private RegionalForecastGroupStores() {}

    public static RegionalForecastGroupStore newMemoryRegionalForecastGroupStore() {
        return new MemoryRegionalForecastGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalForecastGroupStore newCachedRegionalForecastGroupStore(RegionalForecastGroupStore inner, int ttl, Clock clock) {
        return new CachedRegionalForecastGroupStore(
                inner,
                Caches.<RegionalForecastGroup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalForecastGroup> findRegionalForecastGroups(RegionalForecastGroupStore store, RegionalForecastGroupQuery query) {
        return query.apply(store.list());
    }
}
