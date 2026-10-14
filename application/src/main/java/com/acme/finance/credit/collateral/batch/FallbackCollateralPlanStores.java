package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCollateralPlanStores {
    private FallbackCollateralPlanStores() {}

    public static FallbackCollateralPlanStore newMemoryFallbackCollateralPlanStore() {
        return new MemoryFallbackCollateralPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCollateralPlanStore newCachedFallbackCollateralPlanStore(FallbackCollateralPlanStore inner, int ttl, Clock clock) {
        return new CachedFallbackCollateralPlanStore(
                inner,
                Caches.<FallbackCollateralPlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCollateralPlan> findFallbackCollateralPlans(FallbackCollateralPlanStore store, FallbackCollateralPlanQuery query) {
        return query.apply(store.list());
    }
}
