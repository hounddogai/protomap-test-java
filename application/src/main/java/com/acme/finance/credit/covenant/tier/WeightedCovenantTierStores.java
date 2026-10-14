package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCovenantTierStores {
    private WeightedCovenantTierStores() {}

    public static WeightedCovenantTierStore newMemoryWeightedCovenantTierStore() {
        return new MemoryWeightedCovenantTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCovenantTierStore newCachedWeightedCovenantTierStore(WeightedCovenantTierStore inner, int ttl, Clock clock) {
        return new CachedWeightedCovenantTierStore(
                inner,
                Caches.<WeightedCovenantTier>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCovenantTier> findWeightedCovenantTiers(WeightedCovenantTierStore store, WeightedCovenantTierQuery query) {
        return query.apply(store.list());
    }
}
