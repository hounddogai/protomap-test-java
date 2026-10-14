package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalFundMetricStores {
    private RegionalFundMetricStores() {}

    public static RegionalFundMetricStore newMemoryRegionalFundMetricStore() {
        return new MemoryRegionalFundMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalFundMetricStore newCachedRegionalFundMetricStore(RegionalFundMetricStore inner, int ttl, Clock clock) {
        return new CachedRegionalFundMetricStore(inner, Caches.<RegionalFundMetric>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RegionalFundMetric> findRegionalFundMetrics(RegionalFundMetricStore store, RegionalFundMetricQuery query) {
        return query.apply(store.list());
    }
}
