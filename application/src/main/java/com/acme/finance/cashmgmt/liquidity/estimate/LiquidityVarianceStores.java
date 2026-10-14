package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityVarianceStores {
    private LiquidityVarianceStores() {}

    public static LiquidityVarianceStore newMemoryLiquidityVarianceStore() {
        return new MemoryLiquidityVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityVarianceStore newCachedLiquidityVarianceStore(LiquidityVarianceStore inner, int ttl, Clock clock) {
        return new CachedLiquidityVarianceStore(inner, Caches.<LiquidityVariance>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LiquidityVariance> findLiquidityVariances(LiquidityVarianceStore store, LiquidityVarianceQuery query) {
        return query.apply(store.list());
    }
}
