package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredFundTierStores {
    private TieredFundTierStores() {}

    public static TieredFundTierStore newMemoryTieredFundTierStore() {
        return new MemoryTieredFundTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredFundTierStore newCachedTieredFundTierStore(TieredFundTierStore inner, int ttl, Clock clock) {
        return new CachedTieredFundTierStore(inner, Caches.<TieredFundTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TieredFundTier> findTieredFundTiers(TieredFundTierStore store, TieredFundTierQuery query) {
        return query.apply(store.list());
    }
}
