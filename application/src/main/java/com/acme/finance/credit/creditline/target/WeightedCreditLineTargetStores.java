package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCreditLineTargetStores {
    private WeightedCreditLineTargetStores() {}

    public static WeightedCreditLineTargetStore newMemoryWeightedCreditLineTargetStore() {
        return new MemoryWeightedCreditLineTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCreditLineTargetStore newCachedWeightedCreditLineTargetStore(WeightedCreditLineTargetStore inner, int ttl, Clock clock) {
        return new CachedWeightedCreditLineTargetStore(
                inner,
                Caches.<WeightedCreditLineTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCreditLineTarget> findWeightedCreditLineTargets(WeightedCreditLineTargetStore store, WeightedCreditLineTargetQuery query) {
        return query.apply(store.list());
    }
}
