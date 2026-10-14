package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFundVarianceStores {
    private GlobalFundVarianceStores() {}

    public static GlobalFundVarianceStore newMemoryGlobalFundVarianceStore() {
        return new MemoryGlobalFundVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFundVarianceStore newCachedGlobalFundVarianceStore(GlobalFundVarianceStore inner, int ttl, Clock clock) {
        return new CachedGlobalFundVarianceStore(inner, Caches.<GlobalFundVariance>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalFundVariance> findGlobalFundVariances(GlobalFundVarianceStore store, GlobalFundVarianceQuery query) {
        return query.apply(store.list());
    }
}
