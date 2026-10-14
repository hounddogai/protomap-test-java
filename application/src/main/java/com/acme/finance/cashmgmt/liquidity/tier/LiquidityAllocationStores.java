package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityAllocationStores {
    private LiquidityAllocationStores() {}

    public static LiquidityAllocationStore newMemoryLiquidityAllocationStore() {
        return new MemoryLiquidityAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityAllocationStore newCachedLiquidityAllocationStore(LiquidityAllocationStore inner, int ttl, Clock clock) {
        return new CachedLiquidityAllocationStore(inner, Caches.<LiquidityAllocation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LiquidityAllocation> findLiquidityAllocations(LiquidityAllocationStore store, LiquidityAllocationQuery query) {
        return query.apply(store.list());
    }
}
