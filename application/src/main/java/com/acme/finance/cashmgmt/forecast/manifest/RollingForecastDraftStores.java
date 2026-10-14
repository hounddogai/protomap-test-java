package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingForecastDraftStores {
    private RollingForecastDraftStores() {}

    public static RollingForecastDraftStore newMemoryRollingForecastDraftStore() {
        return new MemoryRollingForecastDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingForecastDraftStore newCachedRollingForecastDraftStore(RollingForecastDraftStore inner, int ttl, Clock clock) {
        return new CachedRollingForecastDraftStore(
                inner,
                Caches.<RollingForecastDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingForecastDraft> findRollingForecastDrafts(RollingForecastDraftStore store, RollingForecastDraftQuery query) {
        return query.apply(store.list());
    }
}
