package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCapitalCallVarianceStores {
    private LegacyCapitalCallVarianceStores() {}

    public static LegacyCapitalCallVarianceStore newMemoryLegacyCapitalCallVarianceStore() {
        return new MemoryLegacyCapitalCallVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCapitalCallVarianceStore newCachedLegacyCapitalCallVarianceStore(LegacyCapitalCallVarianceStore inner, int ttl, Clock clock) {
        return new CachedLegacyCapitalCallVarianceStore(
                inner,
                Caches.<LegacyCapitalCallVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCapitalCallVariance> findLegacyCapitalCallVariances(LegacyCapitalCallVarianceStore store, LegacyCapitalCallVarianceQuery query) {
        return query.apply(store.list());
    }
}
