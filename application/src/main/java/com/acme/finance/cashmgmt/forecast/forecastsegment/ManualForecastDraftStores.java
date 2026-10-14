package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualForecastDraftStores {
    private ManualForecastDraftStores() {}

    public static ManualForecastDraftStore newMemoryManualForecastDraftStore() {
        return new MemoryManualForecastDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualForecastDraftStore newCachedManualForecastDraftStore(ManualForecastDraftStore inner, int ttl, Clock clock) {
        return new CachedManualForecastDraftStore(
                inner,
                Caches.<ManualForecastDraft>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualForecastDraft> findManualForecastDrafts(ManualForecastDraftStore store, ManualForecastDraftQuery query) {
        return query.apply(store.list());
    }
}
