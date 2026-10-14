package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedDriverTierStores {
    private WeightedDriverTierStores() {}

    public static WeightedDriverTierStore newMemoryWeightedDriverTierStore() {
        return new MemoryWeightedDriverTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedDriverTierStore newCachedWeightedDriverTierStore(WeightedDriverTierStore inner, int ttl, Clock clock) {
        return new CachedWeightedDriverTierStore(inner, Caches.<WeightedDriverTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<WeightedDriverTier> findWeightedDriverTiers(WeightedDriverTierStore store, WeightedDriverTierQuery query) {
        return query.apply(store.list());
    }
}
