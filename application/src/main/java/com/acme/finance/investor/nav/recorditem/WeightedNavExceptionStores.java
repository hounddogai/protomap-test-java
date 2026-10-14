package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedNavExceptionStores {
    private WeightedNavExceptionStores() {}

    public static WeightedNavExceptionStore newMemoryWeightedNavExceptionStore() {
        return new MemoryWeightedNavExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedNavExceptionStore newCachedWeightedNavExceptionStore(WeightedNavExceptionStore inner, int ttl, Clock clock) {
        return new CachedWeightedNavExceptionStore(
                inner,
                Caches.<WeightedNavException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedNavException> findWeightedNavExceptions(WeightedNavExceptionStore store, WeightedNavExceptionQuery query) {
        return query.apply(store.list());
    }
}
