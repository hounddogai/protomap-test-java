package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastProfileStores {
    private ForecastProfileStores() {}

    public static ForecastProfileStore newMemoryForecastProfileStore() {
        return new MemoryForecastProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastProfileStore newCachedForecastProfileStore(ForecastProfileStore inner, int ttl, Clock clock) {
        return new CachedForecastProfileStore(inner, Caches.<ForecastProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ForecastProfile> findForecastProfiles(ForecastProfileStore store, ForecastProfileQuery query) {
        return query.apply(store.list());
    }
}
