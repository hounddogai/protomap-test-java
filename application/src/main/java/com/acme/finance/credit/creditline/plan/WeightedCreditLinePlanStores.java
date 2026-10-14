package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCreditLinePlanStores {
    private WeightedCreditLinePlanStores() {}

    public static WeightedCreditLinePlanStore newMemoryWeightedCreditLinePlanStore() {
        return new MemoryWeightedCreditLinePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCreditLinePlanStore newCachedWeightedCreditLinePlanStore(WeightedCreditLinePlanStore inner, int ttl, Clock clock) {
        return new CachedWeightedCreditLinePlanStore(
                inner,
                Caches.<WeightedCreditLinePlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCreditLinePlan> findWeightedCreditLinePlans(WeightedCreditLinePlanStore store, WeightedCreditLinePlanQuery query) {
        return query.apply(store.list());
    }
}
