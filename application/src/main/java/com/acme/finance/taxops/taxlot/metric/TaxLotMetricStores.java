package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotMetricStores {
    private TaxLotMetricStores() {}

    public static TaxLotMetricStore newMemoryTaxLotMetricStore() {
        return new MemoryTaxLotMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotMetricStore newCachedTaxLotMetricStore(TaxLotMetricStore inner, int ttl, Clock clock) {
        return new CachedTaxLotMetricStore(inner, Caches.<TaxLotMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxLotMetric> findTaxLotMetrics(TaxLotMetricStore store, TaxLotMetricQuery query) {
        return query.apply(store.list());
    }
}
