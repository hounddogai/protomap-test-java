package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTemplateMetricStores {
    private DefaultTemplateMetricStores() {}

    public static DefaultTemplateMetricStore newMemoryDefaultTemplateMetricStore() {
        return new MemoryDefaultTemplateMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTemplateMetricStore newCachedDefaultTemplateMetricStore(DefaultTemplateMetricStore inner, int ttl, Clock clock) {
        return new CachedDefaultTemplateMetricStore(
                inner,
                Caches.<DefaultTemplateMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultTemplateMetric> findDefaultTemplateMetrics(DefaultTemplateMetricStore store, DefaultTemplateMetricQuery query) {
        return query.apply(store.list());
    }
}
