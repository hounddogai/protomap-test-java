package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPlanVersionRollupStores {
    private LegacyPlanVersionRollupStores() {}

    public static LegacyPlanVersionRollupStore newMemoryLegacyPlanVersionRollupStore() {
        return new MemoryLegacyPlanVersionRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPlanVersionRollupStore newCachedLegacyPlanVersionRollupStore(LegacyPlanVersionRollupStore inner, int ttl, Clock clock) {
        return new CachedLegacyPlanVersionRollupStore(
                inner,
                Caches.<LegacyPlanVersionRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPlanVersionRollup> findLegacyPlanVersionRollups(LegacyPlanVersionRollupStore store, LegacyPlanVersionRollupQuery query) {
        return query.apply(store.list());
    }
}
