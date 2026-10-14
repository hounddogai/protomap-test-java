package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedWithholdingBundleStores {
    private WeightedWithholdingBundleStores() {}

    public static WeightedWithholdingBundleStore newMemoryWeightedWithholdingBundleStore() {
        return new MemoryWeightedWithholdingBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedWithholdingBundleStore newCachedWeightedWithholdingBundleStore(WeightedWithholdingBundleStore inner, int ttl, Clock clock) {
        return new CachedWeightedWithholdingBundleStore(
                inner,
                Caches.<WeightedWithholdingBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedWithholdingBundle> findWeightedWithholdingBundles(WeightedWithholdingBundleStore store, WeightedWithholdingBundleQuery query) {
        return query.apply(store.list());
    }
}
