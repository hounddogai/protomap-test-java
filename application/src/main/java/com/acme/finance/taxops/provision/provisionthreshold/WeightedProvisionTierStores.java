package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedProvisionTierStores {
    private WeightedProvisionTierStores() {}

    public static WeightedProvisionTierStore newMemoryWeightedProvisionTierStore() {
        return new MemoryWeightedProvisionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedProvisionTierStore newCachedWeightedProvisionTierStore(WeightedProvisionTierStore inner, int ttl, Clock clock) {
        return new CachedWeightedProvisionTierStore(
                inner,
                Caches.<WeightedProvisionTier>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedProvisionTier> findWeightedProvisionTiers(WeightedProvisionTierStore store, WeightedProvisionTierQuery query) {
        return query.apply(store.list());
    }
}
