package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityRuleStores {
    private LiquidityRuleStores() {}

    public static LiquidityRuleStore newMemoryLiquidityRuleStore() {
        return new MemoryLiquidityRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityRuleStore newCachedLiquidityRuleStore(LiquidityRuleStore inner, int ttl, Clock clock) {
        return new CachedLiquidityRuleStore(inner, Caches.<LiquidityRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LiquidityRule> findLiquidityRules(LiquidityRuleStore store, LiquidityRuleQuery query) {
        return query.apply(store.list());
    }
}
