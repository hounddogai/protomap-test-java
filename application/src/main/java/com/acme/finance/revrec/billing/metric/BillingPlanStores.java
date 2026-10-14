package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingPlanStores {
    private BillingPlanStores() {}

    public static BillingPlanStore newMemoryBillingPlanStore() {
        return new MemoryBillingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingPlanStore newCachedBillingPlanStore(BillingPlanStore inner, int ttl, Clock clock) {
        return new CachedBillingPlanStore(inner, Caches.<BillingPlan>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BillingPlan> findBillingPlans(BillingPlanStore store, BillingPlanQuery query) {
        return query.apply(store.list());
    }
}
