package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingScenarioBundleStores {
    private RollingScenarioBundleStores() {}

    public static RollingScenarioBundleStore newMemoryRollingScenarioBundleStore() {
        return new MemoryRollingScenarioBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingScenarioBundleStore newCachedRollingScenarioBundleStore(RollingScenarioBundleStore inner, int ttl, Clock clock) {
        return new CachedRollingScenarioBundleStore(
                inner,
                Caches.<RollingScenarioBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingScenarioBundle> findRollingScenarioBundles(RollingScenarioBundleStore store, RollingScenarioBundleQuery query) {
        return query.apply(store.list());
    }
}
