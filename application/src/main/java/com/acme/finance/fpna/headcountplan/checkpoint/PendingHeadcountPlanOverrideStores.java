package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingHeadcountPlanOverrideStores {
    private PendingHeadcountPlanOverrideStores() {}

    public static PendingHeadcountPlanOverrideStore newMemoryPendingHeadcountPlanOverrideStore() {
        return new MemoryPendingHeadcountPlanOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingHeadcountPlanOverrideStore newCachedPendingHeadcountPlanOverrideStore(PendingHeadcountPlanOverrideStore inner, int ttl, Clock clock) {
        return new CachedPendingHeadcountPlanOverrideStore(
                inner,
                Caches.<PendingHeadcountPlanOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingHeadcountPlanOverride> findPendingHeadcountPlanOverrides(PendingHeadcountPlanOverrideStore store, PendingHeadcountPlanOverrideQuery query) {
        return query.apply(store.list());
    }
}
