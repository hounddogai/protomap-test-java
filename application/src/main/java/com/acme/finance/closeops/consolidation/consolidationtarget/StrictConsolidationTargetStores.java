package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictConsolidationTargetStores {
    private StrictConsolidationTargetStores() {}

    public static StrictConsolidationTargetStore newMemoryStrictConsolidationTargetStore() {
        return new MemoryStrictConsolidationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictConsolidationTargetStore newCachedStrictConsolidationTargetStore(StrictConsolidationTargetStore inner, int ttl, Clock clock) {
        return new CachedStrictConsolidationTargetStore(
                inner,
                Caches.<StrictConsolidationTarget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictConsolidationTarget> findStrictConsolidationTargets(StrictConsolidationTargetStore store, StrictConsolidationTargetQuery query) {
        return query.apply(store.list());
    }
}
