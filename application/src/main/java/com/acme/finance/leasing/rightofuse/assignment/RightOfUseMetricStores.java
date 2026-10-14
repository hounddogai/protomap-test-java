package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseMetricStores {
    private RightOfUseMetricStores() {}

    public static RightOfUseMetricStore newMemoryRightOfUseMetricStore() {
        return new MemoryRightOfUseMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseMetricStore newCachedRightOfUseMetricStore(RightOfUseMetricStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseMetricStore(inner, Caches.<RightOfUseMetric>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RightOfUseMetric> findRightOfUseMetrics(RightOfUseMetricStore store, RightOfUseMetricQuery query) {
        return query.apply(store.list());
    }
}
