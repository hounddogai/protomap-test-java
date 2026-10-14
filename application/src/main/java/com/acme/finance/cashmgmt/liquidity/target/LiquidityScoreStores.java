package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityScoreStores {
    private LiquidityScoreStores() {}

    public static LiquidityScoreStore newMemoryLiquidityScoreStore() {
        return new MemoryLiquidityScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityScoreStore newCachedLiquidityScoreStore(LiquidityScoreStore inner, int ttl, Clock clock) {
        return new CachedLiquidityScoreStore(inner, Caches.<LiquidityScore>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityScore> findLiquidityScores(LiquidityScoreStore store, LiquidityScoreQuery query) {
        return query.apply(store.list());
    }
}
