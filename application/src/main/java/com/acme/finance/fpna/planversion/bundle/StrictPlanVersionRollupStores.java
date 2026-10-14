package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPlanVersionRollupStores {
    private StrictPlanVersionRollupStores() {}

    public static StrictPlanVersionRollupStore newMemoryStrictPlanVersionRollupStore() {
        return new MemoryStrictPlanVersionRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPlanVersionRollupStore newCachedStrictPlanVersionRollupStore(StrictPlanVersionRollupStore inner, int ttl, Clock clock) {
        return new CachedStrictPlanVersionRollupStore(
                inner,
                Caches.<StrictPlanVersionRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictPlanVersionRollup> findStrictPlanVersionRollups(StrictPlanVersionRollupStore store, StrictPlanVersionRollupQuery query) {
        return query.apply(store.list());
    }
}
