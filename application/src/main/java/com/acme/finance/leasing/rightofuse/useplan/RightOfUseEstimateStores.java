package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseEstimateStores {
    private RightOfUseEstimateStores() {}

    public static RightOfUseEstimateStore newMemoryRightOfUseEstimateStore() {
        return new MemoryRightOfUseEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseEstimateStore newCachedRightOfUseEstimateStore(RightOfUseEstimateStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseEstimateStore(inner, Caches.<RightOfUseEstimate>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RightOfUseEstimate> findRightOfUseEstimates(RightOfUseEstimateStore store, RightOfUseEstimateQuery query) {
        return query.apply(store.list());
    }
}
