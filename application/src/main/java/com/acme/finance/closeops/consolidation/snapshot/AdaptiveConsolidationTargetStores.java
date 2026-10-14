package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveConsolidationTargetStores {
    private AdaptiveConsolidationTargetStores() {}

    public static AdaptiveConsolidationTargetStore newMemoryAdaptiveConsolidationTargetStore() {
        return new MemoryAdaptiveConsolidationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveConsolidationTargetStore newCachedAdaptiveConsolidationTargetStore(AdaptiveConsolidationTargetStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveConsolidationTargetStore(
                inner,
                Caches.<AdaptiveConsolidationTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveConsolidationTarget> findAdaptiveConsolidationTargets(AdaptiveConsolidationTargetStore store, AdaptiveConsolidationTargetQuery query) {
        return query.apply(store.list());
    }
}
