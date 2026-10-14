package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionPlanStores {
    private CashPositionPlanStores() {}

    public static CashPositionPlanStore newMemoryCashPositionPlanStore() {
        return new MemoryCashPositionPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionPlanStore newCachedCashPositionPlanStore(CashPositionPlanStore inner, int ttl, Clock clock) {
        return new CachedCashPositionPlanStore(inner, Caches.<CashPositionPlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CashPositionPlan> findCashPositionPlans(CashPositionPlanStore store, CashPositionPlanQuery query) {
        return query.apply(store.list());
    }
}
