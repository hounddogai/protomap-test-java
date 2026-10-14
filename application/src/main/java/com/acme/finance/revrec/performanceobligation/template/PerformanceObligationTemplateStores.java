package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationTemplateStores {
    private PerformanceObligationTemplateStores() {}

    public static PerformanceObligationTemplateStore newMemoryPerformanceObligationTemplateStore() {
        return new MemoryPerformanceObligationTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationTemplateStore newCachedPerformanceObligationTemplateStore(PerformanceObligationTemplateStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationTemplateStore(
                inner,
                Caches.<PerformanceObligationTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationTemplate> findPerformanceObligationTemplates(PerformanceObligationTemplateStore store, PerformanceObligationTemplateQuery query) {
        return query.apply(store.list());
    }
}
