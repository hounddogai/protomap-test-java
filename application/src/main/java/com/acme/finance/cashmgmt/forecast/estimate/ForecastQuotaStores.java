package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastQuotaStores {
    private ForecastQuotaStores() {}

    public static ForecastQuotaStore newMemoryForecastQuotaStore() {
        return new MemoryForecastQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastQuotaStore newCachedForecastQuotaStore(ForecastQuotaStore inner, int ttl, Clock clock) {
        return new CachedForecastQuotaStore(inner, Caches.<ForecastQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastQuota> findForecastQuotas(ForecastQuotaStore store, ForecastQuotaQuery query) {
        return query.apply(store.list());
    }
}
