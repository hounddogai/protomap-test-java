package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityExceptionStores {
    private LiquidityExceptionStores() {}

    public static LiquidityExceptionStore newMemoryLiquidityExceptionStore() {
        return new MemoryLiquidityExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityExceptionStore newCachedLiquidityExceptionStore(LiquidityExceptionStore inner, int ttl, Clock clock) {
        return new CachedLiquidityExceptionStore(inner, Caches.<LiquidityException>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LiquidityException> findLiquidityExceptions(LiquidityExceptionStore store, LiquidityExceptionQuery query) {
        return query.apply(store.list());
    }
}
