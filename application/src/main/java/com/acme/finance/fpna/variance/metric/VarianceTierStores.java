package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceTierStores {
    private VarianceTierStores() {}

    public static VarianceTierStore newMemoryVarianceTierStore() {
        return new MemoryVarianceTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceTierStore newCachedVarianceTierStore(VarianceTierStore inner, int ttl, Clock clock) {
        return new CachedVarianceTierStore(inner, Caches.<VarianceTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VarianceTier> findVarianceTiers(VarianceTierStore store, VarianceTierQuery query) {
        return query.apply(store.list());
    }
}
