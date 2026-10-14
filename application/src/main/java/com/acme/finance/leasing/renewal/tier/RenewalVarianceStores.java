package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalVarianceStores {
    private RenewalVarianceStores() {}

    public static RenewalVarianceStore newMemoryRenewalVarianceStore() {
        return new MemoryRenewalVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalVarianceStore newCachedRenewalVarianceStore(RenewalVarianceStore inner, int ttl, Clock clock) {
        return new CachedRenewalVarianceStore(inner, Caches.<RenewalVariance>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RenewalVariance> findRenewalVariances(RenewalVarianceStore store, RenewalVarianceQuery query) {
        return query.apply(store.list());
    }
}
