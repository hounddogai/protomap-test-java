package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingStatutoryReturnEstimateStores {
    private RollingStatutoryReturnEstimateStores() {}

    public static RollingStatutoryReturnEstimateStore newMemoryRollingStatutoryReturnEstimateStore() {
        return new MemoryRollingStatutoryReturnEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingStatutoryReturnEstimateStore newCachedRollingStatutoryReturnEstimateStore(RollingStatutoryReturnEstimateStore inner, int ttl, Clock clock) {
        return new CachedRollingStatutoryReturnEstimateStore(
                inner,
                Caches.<RollingStatutoryReturnEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingStatutoryReturnEstimate> findRollingStatutoryReturnEstimates(RollingStatutoryReturnEstimateStore store, RollingStatutoryReturnEstimateQuery query) {
        return query.apply(store.list());
    }
}
