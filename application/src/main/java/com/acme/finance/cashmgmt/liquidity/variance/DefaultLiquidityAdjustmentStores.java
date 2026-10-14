package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultLiquidityAdjustmentStores {
    private DefaultLiquidityAdjustmentStores() {}

    public static DefaultLiquidityAdjustmentStore newMemoryDefaultLiquidityAdjustmentStore() {
        return new MemoryDefaultLiquidityAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultLiquidityAdjustmentStore newCachedDefaultLiquidityAdjustmentStore(DefaultLiquidityAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultLiquidityAdjustmentStore(
                inner,
                Caches.<DefaultLiquidityAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultLiquidityAdjustment> findDefaultLiquidityAdjustments(DefaultLiquidityAdjustmentStore store, DefaultLiquidityAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
