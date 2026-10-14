package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedForecastAuditStores {
    private CappedForecastAuditStores() {}

    public static CappedForecastAuditStore newMemoryCappedForecastAuditStore() {
        return new MemoryCappedForecastAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedForecastAuditStore newCachedCappedForecastAuditStore(CappedForecastAuditStore inner, int ttl, Clock clock) {
        return new CachedCappedForecastAuditStore(
                inner,
                Caches.<CappedForecastAudit>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedForecastAudit> findCappedForecastAudits(CappedForecastAuditStore store, CappedForecastAuditQuery query) {
        return query.apply(store.list());
    }
}
