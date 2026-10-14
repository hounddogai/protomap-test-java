package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnPlanStores {
    private StatutoryReturnPlanStores() {}

    public static StatutoryReturnPlanStore newMemoryStatutoryReturnPlanStore() {
        return new MemoryStatutoryReturnPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnPlanStore newCachedStatutoryReturnPlanStore(StatutoryReturnPlanStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnPlanStore(
                inner,
                Caches.<StatutoryReturnPlan>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnPlan> findStatutoryReturnPlans(StatutoryReturnPlanStore store, StatutoryReturnPlanQuery query) {
        return query.apply(store.list());
    }
}
