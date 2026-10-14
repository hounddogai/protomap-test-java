package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityDraftStores {
    private LiquidityDraftStores() {}

    public static LiquidityDraftStore newMemoryLiquidityDraftStore() {
        return new MemoryLiquidityDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityDraftStore newCachedLiquidityDraftStore(LiquidityDraftStore inner, int ttl, Clock clock) {
        return new CachedLiquidityDraftStore(inner, Caches.<LiquidityDraft>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LiquidityDraft> findLiquidityDrafts(LiquidityDraftStore store, LiquidityDraftQuery query) {
        return query.apply(store.list());
    }
}
