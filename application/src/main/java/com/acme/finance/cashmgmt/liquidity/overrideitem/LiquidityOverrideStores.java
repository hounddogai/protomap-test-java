package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityOverrideStores {
    private LiquidityOverrideStores() {}

    public static LiquidityOverrideStore newMemoryLiquidityOverrideStore() {
        return new MemoryLiquidityOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityOverrideStore newCachedLiquidityOverrideStore(LiquidityOverrideStore inner, int ttl, Clock clock) {
        return new CachedLiquidityOverrideStore(inner, Caches.<LiquidityOverride>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityOverride> findLiquidityOverrides(LiquidityOverrideStore store, LiquidityOverrideQuery query) {
        return query.apply(store.list());
    }
}
