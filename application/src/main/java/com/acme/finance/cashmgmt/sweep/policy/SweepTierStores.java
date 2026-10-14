package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepTierStores {
    private SweepTierStores() {}

    public static SweepTierStore newMemorySweepTierStore() {
        return new MemorySweepTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepTierStore newCachedSweepTierStore(SweepTierStore inner, int ttl, Clock clock) {
        return new CachedSweepTierStore(inner, Caches.<SweepTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SweepTier> findSweepTiers(SweepTierStore store, SweepTierQuery query) {
        return query.apply(store.list());
    }
}
