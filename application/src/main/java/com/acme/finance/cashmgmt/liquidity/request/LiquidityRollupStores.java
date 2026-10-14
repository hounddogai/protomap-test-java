package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityRollupStores {
    private LiquidityRollupStores() {}

    public static LiquidityRollupStore newMemoryLiquidityRollupStore() {
        return new MemoryLiquidityRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityRollupStore newCachedLiquidityRollupStore(LiquidityRollupStore inner, int ttl, Clock clock) {
        return new CachedLiquidityRollupStore(inner, Caches.<LiquidityRollup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LiquidityRollup> findLiquidityRollups(LiquidityRollupStore store, LiquidityRollupQuery query) {
        return query.apply(store.list());
    }
}
