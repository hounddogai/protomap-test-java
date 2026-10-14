package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceRollupStores {
    private VarianceRollupStores() {}

    public static VarianceRollupStore newMemoryVarianceRollupStore() {
        return new MemoryVarianceRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceRollupStore newCachedVarianceRollupStore(VarianceRollupStore inner, int ttl, Clock clock) {
        return new CachedVarianceRollupStore(inner, Caches.<VarianceRollup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VarianceRollup> findVarianceRollups(VarianceRollupStore store, VarianceRollupQuery query) {
        return query.apply(store.list());
    }
}
