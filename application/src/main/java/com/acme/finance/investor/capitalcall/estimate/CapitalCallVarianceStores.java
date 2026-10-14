package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallVarianceStores {
    private CapitalCallVarianceStores() {}

    public static CapitalCallVarianceStore newMemoryCapitalCallVarianceStore() {
        return new MemoryCapitalCallVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallVarianceStore newCachedCapitalCallVarianceStore(CapitalCallVarianceStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallVarianceStore(
                inner,
                Caches.<CapitalCallVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallVariance> findCapitalCallVariances(CapitalCallVarianceStore store, CapitalCallVarianceQuery query) {
        return query.apply(store.list());
    }
}
