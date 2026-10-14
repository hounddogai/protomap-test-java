package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultLiquidityRollupStores {
    private DefaultLiquidityRollupStores() {}

    public static DefaultLiquidityRollupStore newMemoryDefaultLiquidityRollupStore() {
        return new MemoryDefaultLiquidityRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultLiquidityRollupStore newCachedDefaultLiquidityRollupStore(DefaultLiquidityRollupStore inner, int ttl, Clock clock) {
        return new CachedDefaultLiquidityRollupStore(
                inner,
                Caches.<DefaultLiquidityRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultLiquidityRollup> findDefaultLiquidityRollups(DefaultLiquidityRollupStore store, DefaultLiquidityRollupQuery query) {
        return query.apply(store.list());
    }
}
