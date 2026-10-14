package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAccrualPlanStores {
    private RegionalAccrualPlanStores() {}

    public static RegionalAccrualPlanStore newMemoryRegionalAccrualPlanStore() {
        return new MemoryRegionalAccrualPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAccrualPlanStore newCachedRegionalAccrualPlanStore(RegionalAccrualPlanStore inner, int ttl, Clock clock) {
        return new CachedRegionalAccrualPlanStore(
                inner,
                Caches.<RegionalAccrualPlan>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAccrualPlan> findRegionalAccrualPlans(RegionalAccrualPlanStore store, RegionalAccrualPlanQuery query) {
        return query.apply(store.list());
    }
}
