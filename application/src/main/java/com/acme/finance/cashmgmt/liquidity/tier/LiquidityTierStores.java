package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityTierStores {
    private LiquidityTierStores() {}

    public static LiquidityTierStore newMemoryLiquidityTierStore() {
        return new MemoryLiquidityTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityTierStore newCachedLiquidityTierStore(LiquidityTierStore inner, int ttl, Clock clock) {
        return new CachedLiquidityTierStore(inner, Caches.<LiquidityTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LiquidityTier> findLiquidityTiers(LiquidityTierStore store, LiquidityTierQuery query) {
        return query.apply(store.list());
    }
}
