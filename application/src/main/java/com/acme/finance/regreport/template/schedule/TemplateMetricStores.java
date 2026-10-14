package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateMetricStores {
    private TemplateMetricStores() {}

    public static TemplateMetricStore newMemoryTemplateMetricStore() {
        return new MemoryTemplateMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateMetricStore newCachedTemplateMetricStore(TemplateMetricStore inner, int ttl, Clock clock) {
        return new CachedTemplateMetricStore(inner, Caches.<TemplateMetric>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateMetric> findTemplateMetrics(TemplateMetricStore store, TemplateMetricQuery query) {
        return query.apply(store.list());
    }
}
