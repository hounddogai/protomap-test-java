package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotVarianceStores {
    private TaxLotVarianceStores() {}

    public static TaxLotVarianceStore newMemoryTaxLotVarianceStore() {
        return new MemoryTaxLotVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotVarianceStore newCachedTaxLotVarianceStore(TaxLotVarianceStore inner, int ttl, Clock clock) {
        return new CachedTaxLotVarianceStore(inner, Caches.<TaxLotVariance>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotVariance> findTaxLotVariances(TaxLotVarianceStore store, TaxLotVarianceQuery query) {
        return query.apply(store.list());
    }
}
