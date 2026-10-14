package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyVarianceTargetStores {
    private LegacyVarianceTargetStores() {}

    public static LegacyVarianceTargetStore newMemoryLegacyVarianceTargetStore() {
        return new MemoryLegacyVarianceTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyVarianceTargetStore newCachedLegacyVarianceTargetStore(LegacyVarianceTargetStore inner, int ttl, Clock clock) {
        return new CachedLegacyVarianceTargetStore(
                inner,
                Caches.<LegacyVarianceTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyVarianceTarget> findLegacyVarianceTargets(LegacyVarianceTargetStore store, LegacyVarianceTargetQuery query) {
        return query.apply(store.list());
    }
}
