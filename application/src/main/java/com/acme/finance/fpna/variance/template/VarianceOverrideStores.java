package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceOverrideStores {
    private VarianceOverrideStores() {}

    public static VarianceOverrideStore newMemoryVarianceOverrideStore() {
        return new MemoryVarianceOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceOverrideStore newCachedVarianceOverrideStore(VarianceOverrideStore inner, int ttl, Clock clock) {
        return new CachedVarianceOverrideStore(inner, Caches.<VarianceOverride>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceOverride> findVarianceOverrides(VarianceOverrideStore store, VarianceOverrideQuery query) {
        return query.apply(store.list());
    }
}
