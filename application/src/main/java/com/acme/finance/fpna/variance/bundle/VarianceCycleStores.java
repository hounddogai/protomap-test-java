package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceCycleStores {
    private VarianceCycleStores() {}

    public static VarianceCycleStore newMemoryVarianceCycleStore() {
        return new MemoryVarianceCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceCycleStore newCachedVarianceCycleStore(VarianceCycleStore inner, int ttl, Clock clock) {
        return new CachedVarianceCycleStore(inner, Caches.<VarianceCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VarianceCycle> findVarianceCycles(VarianceCycleStore store, VarianceCycleQuery query) {
        return query.apply(store.list());
    }
}
