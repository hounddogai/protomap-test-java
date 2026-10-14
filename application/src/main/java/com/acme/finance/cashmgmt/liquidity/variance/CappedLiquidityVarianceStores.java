package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedLiquidityVarianceStores {
    private CappedLiquidityVarianceStores() {}

    public static CappedLiquidityVarianceStore newMemoryCappedLiquidityVarianceStore() {
        return new MemoryCappedLiquidityVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedLiquidityVarianceStore newCachedCappedLiquidityVarianceStore(CappedLiquidityVarianceStore inner, int ttl, Clock clock) {
        return new CachedCappedLiquidityVarianceStore(
                inner,
                Caches.<CappedLiquidityVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedLiquidityVariance> findCappedLiquidityVariances(CappedLiquidityVarianceStore store, CappedLiquidityVarianceQuery query) {
        return query.apply(store.list());
    }
}
