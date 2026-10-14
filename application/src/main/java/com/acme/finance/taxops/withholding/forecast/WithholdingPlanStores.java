package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingPlanStores {
    private WithholdingPlanStores() {}

    public static WithholdingPlanStore newMemoryWithholdingPlanStore() {
        return new MemoryWithholdingPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingPlanStore newCachedWithholdingPlanStore(WithholdingPlanStore inner, int ttl, Clock clock) {
        return new CachedWithholdingPlanStore(inner, Caches.<WithholdingPlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingPlan> findWithholdingPlans(WithholdingPlanStore store, WithholdingPlanQuery query) {
        return query.apply(store.list());
    }
}
