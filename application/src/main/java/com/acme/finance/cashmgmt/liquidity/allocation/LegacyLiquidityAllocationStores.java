package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyLiquidityAllocationStores {
    private LegacyLiquidityAllocationStores() {}

    public static LegacyLiquidityAllocationStore newMemoryLegacyLiquidityAllocationStore() {
        return new MemoryLegacyLiquidityAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyLiquidityAllocationStore newCachedLegacyLiquidityAllocationStore(LegacyLiquidityAllocationStore inner, int ttl, Clock clock) {
        return new CachedLegacyLiquidityAllocationStore(
                inner,
                Caches.<LegacyLiquidityAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyLiquidityAllocation> findLegacyLiquidityAllocations(LegacyLiquidityAllocationStore store, LegacyLiquidityAllocationQuery query) {
        return query.apply(store.list());
    }
}
