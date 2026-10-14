package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingLiquidityVarianceStores {
    private PendingLiquidityVarianceStores() {}

    public static PendingLiquidityVarianceStore newMemoryPendingLiquidityVarianceStore() {
        return new MemoryPendingLiquidityVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingLiquidityVarianceStore newCachedPendingLiquidityVarianceStore(PendingLiquidityVarianceStore inner, int ttl, Clock clock) {
        return new CachedPendingLiquidityVarianceStore(
                inner,
                Caches.<PendingLiquidityVariance>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingLiquidityVariance> findPendingLiquidityVariances(PendingLiquidityVarianceStore store, PendingLiquidityVarianceQuery query) {
        return query.apply(store.list());
    }
}
