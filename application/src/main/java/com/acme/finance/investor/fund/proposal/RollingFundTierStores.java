package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingFundTierStores {
    private RollingFundTierStores() {}

    public static RollingFundTierStore newMemoryRollingFundTierStore() {
        return new MemoryRollingFundTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingFundTierStore newCachedRollingFundTierStore(RollingFundTierStore inner, int ttl, Clock clock) {
        return new CachedRollingFundTierStore(inner, Caches.<RollingFundTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RollingFundTier> findRollingFundTiers(RollingFundTierStore store, RollingFundTierQuery query) {
        return query.apply(store.list());
    }
}
