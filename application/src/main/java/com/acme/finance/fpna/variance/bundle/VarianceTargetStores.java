package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceTargetStores {
    private VarianceTargetStores() {}

    public static VarianceTargetStore newMemoryVarianceTargetStore() {
        return new MemoryVarianceTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceTargetStore newCachedVarianceTargetStore(VarianceTargetStore inner, int ttl, Clock clock) {
        return new CachedVarianceTargetStore(inner, Caches.<VarianceTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceTarget> findVarianceTargets(VarianceTargetStore store, VarianceTargetQuery query) {
        return query.apply(store.list());
    }
}
