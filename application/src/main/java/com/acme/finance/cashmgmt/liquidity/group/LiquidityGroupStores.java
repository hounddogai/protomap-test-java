package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityGroupStores {
    private LiquidityGroupStores() {}

    public static LiquidityGroupStore newMemoryLiquidityGroupStore() {
        return new MemoryLiquidityGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityGroupStore newCachedLiquidityGroupStore(LiquidityGroupStore inner, int ttl, Clock clock) {
        return new CachedLiquidityGroupStore(inner, Caches.<LiquidityGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LiquidityGroup> findLiquidityGroups(LiquidityGroupStore store, LiquidityGroupQuery query) {
        return query.apply(store.list());
    }
}
