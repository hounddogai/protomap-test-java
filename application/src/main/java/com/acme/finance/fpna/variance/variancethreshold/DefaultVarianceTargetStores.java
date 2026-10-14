package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultVarianceTargetStores {
    private DefaultVarianceTargetStores() {}

    public static DefaultVarianceTargetStore newMemoryDefaultVarianceTargetStore() {
        return new MemoryDefaultVarianceTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultVarianceTargetStore newCachedDefaultVarianceTargetStore(DefaultVarianceTargetStore inner, int ttl, Clock clock) {
        return new CachedDefaultVarianceTargetStore(
                inner,
                Caches.<DefaultVarianceTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultVarianceTarget> findDefaultVarianceTargets(DefaultVarianceTargetStore store, DefaultVarianceTargetQuery query) {
        return query.apply(store.list());
    }
}
