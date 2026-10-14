package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationQuotaStores {
    private PerformanceObligationQuotaStores() {}

    public static PerformanceObligationQuotaStore newMemoryPerformanceObligationQuotaStore() {
        return new MemoryPerformanceObligationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationQuotaStore newCachedPerformanceObligationQuotaStore(PerformanceObligationQuotaStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationQuotaStore(
                inner,
                Caches.<PerformanceObligationQuota>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationQuota> findPerformanceObligationQuotas(PerformanceObligationQuotaStore store, PerformanceObligationQuotaQuery query) {
        return query.apply(store.list());
    }
}
