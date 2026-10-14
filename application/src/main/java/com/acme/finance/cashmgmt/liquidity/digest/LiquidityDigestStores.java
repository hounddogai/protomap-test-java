package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityDigestStores {
    private LiquidityDigestStores() {}

    public static LiquidityDigestStore newMemoryLiquidityDigestStore() {
        return new MemoryLiquidityDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityDigestStore newCachedLiquidityDigestStore(LiquidityDigestStore inner, int ttl, Clock clock) {
        return new CachedLiquidityDigestStore(inner, Caches.<LiquidityDigest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityDigest> findLiquidityDigests(LiquidityDigestStore store, LiquidityDigestQuery query) {
        return query.apply(store.list());
    }
}
