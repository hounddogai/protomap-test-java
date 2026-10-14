package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveSchedulePlanStores {
    private AdaptiveSchedulePlanStores() {}

    public static AdaptiveSchedulePlanStore newMemoryAdaptiveSchedulePlanStore() {
        return new MemoryAdaptiveSchedulePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveSchedulePlanStore newCachedAdaptiveSchedulePlanStore(AdaptiveSchedulePlanStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveSchedulePlanStore(
                inner,
                Caches.<AdaptiveSchedulePlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveSchedulePlan> findAdaptiveSchedulePlans(AdaptiveSchedulePlanStore store, AdaptiveSchedulePlanQuery query) {
        return query.apply(store.list());
    }
}
