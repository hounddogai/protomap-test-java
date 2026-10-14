package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCashPositionPlanStores {
    private LenientCashPositionPlanStores() {}

    public static LenientCashPositionPlanStore newMemoryLenientCashPositionPlanStore() {
        return new MemoryLenientCashPositionPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCashPositionPlanStore newCachedLenientCashPositionPlanStore(LenientCashPositionPlanStore inner, int ttl, Clock clock) {
        return new CachedLenientCashPositionPlanStore(
                inner,
                Caches.<LenientCashPositionPlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientCashPositionPlan> findLenientCashPositionPlans(LenientCashPositionPlanStore store, LenientCashPositionPlanQuery query) {
        return query.apply(store.list());
    }
}
