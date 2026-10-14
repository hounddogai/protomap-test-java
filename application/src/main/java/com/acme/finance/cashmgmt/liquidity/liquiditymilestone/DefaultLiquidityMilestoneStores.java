package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultLiquidityMilestoneStores {
    private DefaultLiquidityMilestoneStores() {}

    public static DefaultLiquidityMilestoneStore newMemoryDefaultLiquidityMilestoneStore() {
        return new MemoryDefaultLiquidityMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultLiquidityMilestoneStore newCachedDefaultLiquidityMilestoneStore(DefaultLiquidityMilestoneStore inner, int ttl, Clock clock) {
        return new CachedDefaultLiquidityMilestoneStore(
                inner,
                Caches.<DefaultLiquidityMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultLiquidityMilestone> findDefaultLiquidityMilestones(DefaultLiquidityMilestoneStore store, DefaultLiquidityMilestoneQuery query) {
        return query.apply(store.list());
    }
}
