package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDriverVarianceStores {
    private CappedDriverVarianceStores() {}

    public static CappedDriverVarianceStore newMemoryCappedDriverVarianceStore() {
        return new MemoryCappedDriverVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDriverVarianceStore newCachedCappedDriverVarianceStore(CappedDriverVarianceStore inner, int ttl, Clock clock) {
        return new CachedCappedDriverVarianceStore(
                inner,
                Caches.<CappedDriverVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedDriverVariance> findCappedDriverVariances(CappedDriverVarianceStore store, CappedDriverVarianceQuery query) {
        return query.apply(store.list());
    }
}
