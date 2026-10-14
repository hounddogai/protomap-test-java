package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredLiquidityBudgetStores {
    private TieredLiquidityBudgetStores() {}

    public static TieredLiquidityBudgetStore newMemoryTieredLiquidityBudgetStore() {
        return new MemoryTieredLiquidityBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredLiquidityBudgetStore newCachedTieredLiquidityBudgetStore(TieredLiquidityBudgetStore inner, int ttl, Clock clock) {
        return new CachedTieredLiquidityBudgetStore(
                inner,
                Caches.<TieredLiquidityBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredLiquidityBudget> findTieredLiquidityBudgets(TieredLiquidityBudgetStore store, TieredLiquidityBudgetQuery query) {
        return query.apply(store.list());
    }
}
