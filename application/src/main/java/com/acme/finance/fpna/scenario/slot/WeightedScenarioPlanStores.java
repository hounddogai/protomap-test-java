package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedScenarioPlanStores {
    private WeightedScenarioPlanStores() {}

    public static WeightedScenarioPlanStore newMemoryWeightedScenarioPlanStore() {
        return new MemoryWeightedScenarioPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedScenarioPlanStore newCachedWeightedScenarioPlanStore(WeightedScenarioPlanStore inner, int ttl, Clock clock) {
        return new CachedWeightedScenarioPlanStore(
                inner,
                Caches.<WeightedScenarioPlan>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedScenarioPlan> findWeightedScenarioPlans(WeightedScenarioPlanStore store, WeightedScenarioPlanQuery query) {
        return query.apply(store.list());
    }
}
