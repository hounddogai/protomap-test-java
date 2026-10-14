package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastTemplateStores {
    private ForecastTemplateStores() {}

    public static ForecastTemplateStore newMemoryForecastTemplateStore() {
        return new MemoryForecastTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastTemplateStore newCachedForecastTemplateStore(ForecastTemplateStore inner, int ttl, Clock clock) {
        return new CachedForecastTemplateStore(inner, Caches.<ForecastTemplate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ForecastTemplate> findForecastTemplates(ForecastTemplateStore store, ForecastTemplateQuery query) {
        return query.apply(store.list());
    }
}
