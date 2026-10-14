package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPurchaseCardTierStores {
    private WeightedPurchaseCardTierStores() {}

    public static WeightedPurchaseCardTierStore newMemoryWeightedPurchaseCardTierStore() {
        return new MemoryWeightedPurchaseCardTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPurchaseCardTierStore newCachedWeightedPurchaseCardTierStore(WeightedPurchaseCardTierStore inner, int ttl, Clock clock) {
        return new CachedWeightedPurchaseCardTierStore(
                inner,
                Caches.<WeightedPurchaseCardTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPurchaseCardTier> findWeightedPurchaseCardTiers(WeightedPurchaseCardTierStore store, WeightedPurchaseCardTierQuery query) {
        return query.apply(store.list());
    }
}
