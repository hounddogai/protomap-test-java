package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotPlanStores {
    private TaxLotPlanStores() {}

    public static TaxLotPlanStore newMemoryTaxLotPlanStore() {
        return new MemoryTaxLotPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotPlanStore newCachedTaxLotPlanStore(TaxLotPlanStore inner, int ttl, Clock clock) {
        return new CachedTaxLotPlanStore(inner, Caches.<TaxLotPlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotPlan> findTaxLotPlans(TaxLotPlanStore store, TaxLotPlanQuery query) {
        return query.apply(store.list());
    }
}
