package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundVarianceStores {
    private FundVarianceStores() {}

    public static FundVarianceStore newMemoryFundVarianceStore() {
        return new MemoryFundVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundVarianceStore newCachedFundVarianceStore(FundVarianceStore inner, int ttl, Clock clock) {
        return new CachedFundVarianceStore(inner, Caches.<FundVariance>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FundVariance> findFundVariances(FundVarianceStore store, FundVarianceQuery query) {
        return query.apply(store.list());
    }
}
