package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionMetricStores {
    private CashPositionMetricStores() {}

    public static CashPositionMetricStore newMemoryCashPositionMetricStore() {
        return new MemoryCashPositionMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionMetricStore newCachedCashPositionMetricStore(CashPositionMetricStore inner, int ttl, Clock clock) {
        return new CachedCashPositionMetricStore(inner, Caches.<CashPositionMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CashPositionMetric> findCashPositionMetrics(CashPositionMetricStore store, CashPositionMetricQuery query) {
        return query.apply(store.list());
    }
}
