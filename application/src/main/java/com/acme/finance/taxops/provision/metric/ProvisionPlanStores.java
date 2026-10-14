package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionPlanStores {
    private ProvisionPlanStores() {}

    public static ProvisionPlanStore newMemoryProvisionPlanStore() {
        return new MemoryProvisionPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionPlanStore newCachedProvisionPlanStore(ProvisionPlanStore inner, int ttl, Clock clock) {
        return new CachedProvisionPlanStore(inner, Caches.<ProvisionPlan>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ProvisionPlan> findProvisionPlans(ProvisionPlanStore store, ProvisionPlanQuery query) {
        return query.apply(store.list());
    }
}
