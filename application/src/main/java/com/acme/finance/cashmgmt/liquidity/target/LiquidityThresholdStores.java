package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityThresholdStores {
    private LiquidityThresholdStores() {}

    public static LiquidityThresholdStore newMemoryLiquidityThresholdStore() {
        return new MemoryLiquidityThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityThresholdStore newCachedLiquidityThresholdStore(LiquidityThresholdStore inner, int ttl, Clock clock) {
        return new CachedLiquidityThresholdStore(inner, Caches.<LiquidityThreshold>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityThreshold> findLiquidityThresholds(LiquidityThresholdStore store, LiquidityThresholdQuery query) {
        return query.apply(store.list());
    }
}
