package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCapitalCallTierStores {
    private WeightedCapitalCallTierStores() {}

    public static WeightedCapitalCallTierStore newMemoryWeightedCapitalCallTierStore() {
        return new MemoryWeightedCapitalCallTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCapitalCallTierStore newCachedWeightedCapitalCallTierStore(WeightedCapitalCallTierStore inner, int ttl, Clock clock) {
        return new CachedWeightedCapitalCallTierStore(
                inner,
                Caches.<WeightedCapitalCallTier>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCapitalCallTier> findWeightedCapitalCallTiers(WeightedCapitalCallTierStore store, WeightedCapitalCallTierQuery query) {
        return query.apply(store.list());
    }
}
