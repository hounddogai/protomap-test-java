package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPurchaseCardBundleStores {
    private WeightedPurchaseCardBundleStores() {}

    public static WeightedPurchaseCardBundleStore newMemoryWeightedPurchaseCardBundleStore() {
        return new MemoryWeightedPurchaseCardBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPurchaseCardBundleStore newCachedWeightedPurchaseCardBundleStore(WeightedPurchaseCardBundleStore inner, int ttl, Clock clock) {
        return new CachedWeightedPurchaseCardBundleStore(
                inner,
                Caches.<WeightedPurchaseCardBundle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPurchaseCardBundle> findWeightedPurchaseCardBundles(WeightedPurchaseCardBundleStore store, WeightedPurchaseCardBundleQuery query) {
        return query.apply(store.list());
    }
}
