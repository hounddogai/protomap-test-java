package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredLiquidityScoreStores {
    private TieredLiquidityScoreStores() {}

    public static TieredLiquidityScoreStore newMemoryTieredLiquidityScoreStore() {
        return new MemoryTieredLiquidityScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredLiquidityScoreStore newCachedTieredLiquidityScoreStore(TieredLiquidityScoreStore inner, int ttl, Clock clock) {
        return new CachedTieredLiquidityScoreStore(
                inner,
                Caches.<TieredLiquidityScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredLiquidityScore> findTieredLiquidityScores(TieredLiquidityScoreStore store, TieredLiquidityScoreQuery query) {
        return query.apply(store.list());
    }
}
