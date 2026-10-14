package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPlanVersionRequestStores {
    private ScheduledPlanVersionRequestStores() {}

    public static ScheduledPlanVersionRequestStore newMemoryScheduledPlanVersionRequestStore() {
        return new MemoryScheduledPlanVersionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPlanVersionRequestStore newCachedScheduledPlanVersionRequestStore(ScheduledPlanVersionRequestStore inner, int ttl, Clock clock) {
        return new CachedScheduledPlanVersionRequestStore(
                inner,
                Caches.<ScheduledPlanVersionRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPlanVersionRequest> findScheduledPlanVersionRequests(ScheduledPlanVersionRequestStore store, ScheduledPlanVersionRequestQuery query) {
        return query.apply(store.list());
    }
}
