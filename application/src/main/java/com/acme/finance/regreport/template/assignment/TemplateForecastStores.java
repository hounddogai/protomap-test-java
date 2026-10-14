package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateForecastStores {
    private TemplateForecastStores() {}

    public static TemplateForecastStore newMemoryTemplateForecastStore() {
        return new MemoryTemplateForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateForecastStore newCachedTemplateForecastStore(TemplateForecastStore inner, int ttl, Clock clock) {
        return new CachedTemplateForecastStore(inner, Caches.<TemplateForecast>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TemplateForecast> findTemplateForecasts(TemplateForecastStore store, TemplateForecastQuery query) {
        return query.apply(store.list());
    }
}
