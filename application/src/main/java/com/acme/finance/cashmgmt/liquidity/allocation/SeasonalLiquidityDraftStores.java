package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalLiquidityDraftStores {
    private SeasonalLiquidityDraftStores() {}

    public static SeasonalLiquidityDraftStore newMemorySeasonalLiquidityDraftStore() {
        return new MemorySeasonalLiquidityDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalLiquidityDraftStore newCachedSeasonalLiquidityDraftStore(SeasonalLiquidityDraftStore inner, int ttl, Clock clock) {
        return new CachedSeasonalLiquidityDraftStore(
                inner,
                Caches.<SeasonalLiquidityDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalLiquidityDraft> findSeasonalLiquidityDrafts(SeasonalLiquidityDraftStore store, SeasonalLiquidityDraftQuery query) {
        return query.apply(store.list());
    }
}
