package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingDriverTierStores {
    private RollingDriverTierStores() {}

    public static RollingDriverTierStore newMemoryRollingDriverTierStore() {
        return new MemoryRollingDriverTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingDriverTierStore newCachedRollingDriverTierStore(RollingDriverTierStore inner, int ttl, Clock clock) {
        return new CachedRollingDriverTierStore(inner, Caches.<RollingDriverTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RollingDriverTier> findRollingDriverTiers(RollingDriverTierStore store, RollingDriverTierQuery query) {
        return query.apply(store.list());
    }
}
