package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredLeaseEstimateStores {
    private TieredLeaseEstimateStores() {}

    public static TieredLeaseEstimateStore newMemoryTieredLeaseEstimateStore() {
        return new MemoryTieredLeaseEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredLeaseEstimateStore newCachedTieredLeaseEstimateStore(TieredLeaseEstimateStore inner, int ttl, Clock clock) {
        return new CachedTieredLeaseEstimateStore(
                inner,
                Caches.<TieredLeaseEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredLeaseEstimate> findTieredLeaseEstimates(TieredLeaseEstimateStore store, TieredLeaseEstimateQuery query) {
        return query.apply(store.list());
    }
}
