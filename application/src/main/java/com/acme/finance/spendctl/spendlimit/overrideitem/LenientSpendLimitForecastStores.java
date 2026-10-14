package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientSpendLimitForecastStores {
    private LenientSpendLimitForecastStores() {}

    public static LenientSpendLimitForecastStore newMemoryLenientSpendLimitForecastStore() {
        return new MemoryLenientSpendLimitForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientSpendLimitForecastStore newCachedLenientSpendLimitForecastStore(LenientSpendLimitForecastStore inner, int ttl, Clock clock) {
        return new CachedLenientSpendLimitForecastStore(
                inner,
                Caches.<LenientSpendLimitForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientSpendLimitForecast> findLenientSpendLimitForecasts(LenientSpendLimitForecastStore store, LenientSpendLimitForecastQuery query) {
        return query.apply(store.list());
    }
}
