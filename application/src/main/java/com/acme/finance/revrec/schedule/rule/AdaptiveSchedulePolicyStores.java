package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveSchedulePolicyStores {
    private AdaptiveSchedulePolicyStores() {}

    public static AdaptiveSchedulePolicyStore newMemoryAdaptiveSchedulePolicyStore() {
        return new MemoryAdaptiveSchedulePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveSchedulePolicyStore newCachedAdaptiveSchedulePolicyStore(AdaptiveSchedulePolicyStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveSchedulePolicyStore(
                inner,
                Caches.<AdaptiveSchedulePolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveSchedulePolicy> findAdaptiveSchedulePolicies(AdaptiveSchedulePolicyStore store, AdaptiveSchedulePolicyQuery query) {
        return query.apply(store.list());
    }
}
