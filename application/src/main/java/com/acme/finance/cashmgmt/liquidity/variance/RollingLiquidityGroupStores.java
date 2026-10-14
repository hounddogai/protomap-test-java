package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingLiquidityGroupStores {
    private RollingLiquidityGroupStores() {}

    public static RollingLiquidityGroupStore newMemoryRollingLiquidityGroupStore() {
        return new MemoryRollingLiquidityGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingLiquidityGroupStore newCachedRollingLiquidityGroupStore(RollingLiquidityGroupStore inner, int ttl, Clock clock) {
        return new CachedRollingLiquidityGroupStore(
                inner,
                Caches.<RollingLiquidityGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingLiquidityGroup> findRollingLiquidityGroups(RollingLiquidityGroupStore store, RollingLiquidityGroupQuery query) {
        return query.apply(store.list());
    }
}
