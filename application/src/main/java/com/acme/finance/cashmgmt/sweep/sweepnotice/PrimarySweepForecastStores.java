package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimarySweepForecastStores {
    private PrimarySweepForecastStores() {}

    public static PrimarySweepForecastStore newMemoryPrimarySweepForecastStore() {
        return new MemoryPrimarySweepForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimarySweepForecastStore newCachedPrimarySweepForecastStore(PrimarySweepForecastStore inner, int ttl, Clock clock) {
        return new CachedPrimarySweepForecastStore(
                inner,
                Caches.<PrimarySweepForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimarySweepForecast> findPrimarySweepForecasts(PrimarySweepForecastStore store, PrimarySweepForecastQuery query) {
        return query.apply(store.list());
    }
}
