package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseVarianceStores {
    private RightOfUseVarianceStores() {}

    public static RightOfUseVarianceStore newMemoryRightOfUseVarianceStore() {
        return new MemoryRightOfUseVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseVarianceStore newCachedRightOfUseVarianceStore(RightOfUseVarianceStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseVarianceStore(inner, Caches.<RightOfUseVariance>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RightOfUseVariance> findRightOfUseVariances(RightOfUseVarianceStore store, RightOfUseVarianceQuery query) {
        return query.apply(store.list());
    }
}
