package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedTemplateMetricStores {
    private CappedTemplateMetricStores() {}

    public static CappedTemplateMetricStore newMemoryCappedTemplateMetricStore() {
        return new MemoryCappedTemplateMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedTemplateMetricStore newCachedCappedTemplateMetricStore(CappedTemplateMetricStore inner, int ttl, Clock clock) {
        return new CachedCappedTemplateMetricStore(
                inner,
                Caches.<CappedTemplateMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedTemplateMetric> findCappedTemplateMetrics(CappedTemplateMetricStore store, CappedTemplateMetricQuery query) {
        return query.apply(store.list());
    }
}
