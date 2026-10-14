package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingScenarioCycleStores {
    private RollingScenarioCycleStores() {}

    public static RollingScenarioCycleStore newMemoryRollingScenarioCycleStore() {
        return new MemoryRollingScenarioCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingScenarioCycleStore newCachedRollingScenarioCycleStore(RollingScenarioCycleStore inner, int ttl, Clock clock) {
        return new CachedRollingScenarioCycleStore(
                inner,
                Caches.<RollingScenarioCycle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingScenarioCycle> findRollingScenarioCycles(RollingScenarioCycleStore store, RollingScenarioCycleQuery query) {
        return query.apply(store.list());
    }
}
