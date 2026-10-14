package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictTaxLotPlanStores {
    private StrictTaxLotPlanStores() {}

    public static StrictTaxLotPlanStore newMemoryStrictTaxLotPlanStore() {
        return new MemoryStrictTaxLotPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictTaxLotPlanStore newCachedStrictTaxLotPlanStore(StrictTaxLotPlanStore inner, int ttl, Clock clock) {
        return new CachedStrictTaxLotPlanStore(inner, Caches.<StrictTaxLotPlan>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<StrictTaxLotPlan> findStrictTaxLotPlans(StrictTaxLotPlanStore store, StrictTaxLotPlanQuery query) {
        return query.apply(store.list());
    }
}
