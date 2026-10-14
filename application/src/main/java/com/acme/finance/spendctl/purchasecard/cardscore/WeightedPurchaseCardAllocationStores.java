package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPurchaseCardAllocationStores {
    private WeightedPurchaseCardAllocationStores() {}

    public static WeightedPurchaseCardAllocationStore newMemoryWeightedPurchaseCardAllocationStore() {
        return new MemoryWeightedPurchaseCardAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPurchaseCardAllocationStore newCachedWeightedPurchaseCardAllocationStore(WeightedPurchaseCardAllocationStore inner, int ttl, Clock clock) {
        return new CachedWeightedPurchaseCardAllocationStore(
                inner,
                Caches.<WeightedPurchaseCardAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPurchaseCardAllocation> findWeightedPurchaseCardAllocations(WeightedPurchaseCardAllocationStore store, WeightedPurchaseCardAllocationQuery query) {
        return query.apply(store.list());
    }
}
