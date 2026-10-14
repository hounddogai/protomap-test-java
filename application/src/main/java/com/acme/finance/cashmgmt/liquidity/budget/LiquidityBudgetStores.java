package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityBudgetStores {
    private LiquidityBudgetStores() {}

    public static LiquidityBudgetStore newMemoryLiquidityBudgetStore() {
        return new MemoryLiquidityBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityBudgetStore newCachedLiquidityBudgetStore(LiquidityBudgetStore inner, int ttl, Clock clock) {
        return new CachedLiquidityBudgetStore(inner, Caches.<LiquidityBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LiquidityBudget> findLiquidityBudgets(LiquidityBudgetStore store, LiquidityBudgetQuery query) {
        return query.apply(store.list());
    }
}
