package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledForecastDraftStores {
    private ScheduledForecastDraftStores() {}

    public static ScheduledForecastDraftStore newMemoryScheduledForecastDraftStore() {
        return new MemoryScheduledForecastDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledForecastDraftStore newCachedScheduledForecastDraftStore(ScheduledForecastDraftStore inner, int ttl, Clock clock) {
        return new CachedScheduledForecastDraftStore(
                inner,
                Caches.<ScheduledForecastDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledForecastDraft> findScheduledForecastDrafts(ScheduledForecastDraftStore store, ScheduledForecastDraftQuery query) {
        return query.apply(store.list());
    }
}
