package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientVarianceMilestoneStores {
    private LenientVarianceMilestoneStores() {}

    public static LenientVarianceMilestoneStore newMemoryLenientVarianceMilestoneStore() {
        return new MemoryLenientVarianceMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientVarianceMilestoneStore newCachedLenientVarianceMilestoneStore(LenientVarianceMilestoneStore inner, int ttl, Clock clock) {
        return new CachedLenientVarianceMilestoneStore(
                inner,
                Caches.<LenientVarianceMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientVarianceMilestone> findLenientVarianceMilestones(LenientVarianceMilestoneStore store, LenientVarianceMilestoneQuery query) {
        return query.apply(store.list());
    }
}
