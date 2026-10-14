package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityTemplateStores {
    private LiquidityTemplateStores() {}

    public static LiquidityTemplateStore newMemoryLiquidityTemplateStore() {
        return new MemoryLiquidityTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityTemplateStore newCachedLiquidityTemplateStore(LiquidityTemplateStore inner, int ttl, Clock clock) {
        return new CachedLiquidityTemplateStore(inner, Caches.<LiquidityTemplate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityTemplate> findLiquidityTemplates(LiquidityTemplateStore store, LiquidityTemplateQuery query) {
        return query.apply(store.list());
    }
}
