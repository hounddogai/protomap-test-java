package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedLiquidityRollupStores {
    private CappedLiquidityRollupStores() {}

    public static CappedLiquidityRollupStore newMemoryCappedLiquidityRollupStore() {
        return new MemoryCappedLiquidityRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedLiquidityRollupStore newCachedCappedLiquidityRollupStore(CappedLiquidityRollupStore inner, int ttl, Clock clock) {
        return new CachedCappedLiquidityRollupStore(
                inner,
                Caches.<CappedLiquidityRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedLiquidityRollup> findCappedLiquidityRollups(CappedLiquidityRollupStore store, CappedLiquidityRollupQuery query) {
        return query.apply(store.list());
    }
}
