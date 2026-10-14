package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquiditySegmentStores {
    private LiquiditySegmentStores() {}

    public static LiquiditySegmentStore newMemoryLiquiditySegmentStore() {
        return new MemoryLiquiditySegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquiditySegmentStore newCachedLiquiditySegmentStore(LiquiditySegmentStore inner, int ttl, Clock clock) {
        return new CachedLiquiditySegmentStore(inner, Caches.<LiquiditySegment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LiquiditySegment> findLiquiditySegments(LiquiditySegmentStore store, LiquiditySegmentQuery query) {
        return query.apply(store.list());
    }
}
