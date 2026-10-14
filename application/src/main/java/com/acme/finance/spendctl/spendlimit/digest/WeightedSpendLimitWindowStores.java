package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSpendLimitWindowStores {
    private WeightedSpendLimitWindowStores() {}

    public static WeightedSpendLimitWindowStore newMemoryWeightedSpendLimitWindowStore() {
        return new MemoryWeightedSpendLimitWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSpendLimitWindowStore newCachedWeightedSpendLimitWindowStore(WeightedSpendLimitWindowStore inner, int ttl, Clock clock) {
        return new CachedWeightedSpendLimitWindowStore(
                inner,
                Caches.<WeightedSpendLimitWindow>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSpendLimitWindow> findWeightedSpendLimitWindows(WeightedSpendLimitWindowStore store, WeightedSpendLimitWindowQuery query) {
        return query.apply(store.list());
    }
}
