package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnPlanStores {
    private TaxReturnPlanStores() {}

    public static TaxReturnPlanStore newMemoryTaxReturnPlanStore() {
        return new MemoryTaxReturnPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnPlanStore newCachedTaxReturnPlanStore(TaxReturnPlanStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnPlanStore(inner, Caches.<TaxReturnPlan>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxReturnPlan> findTaxReturnPlans(TaxReturnPlanStore store, TaxReturnPlanQuery query) {
        return query.apply(store.list());
    }
}
