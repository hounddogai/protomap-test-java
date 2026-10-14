package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientScenarioBundleStores {
    private LenientScenarioBundleStores() {}

    public static LenientScenarioBundleStore newMemoryLenientScenarioBundleStore() {
        return new MemoryLenientScenarioBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientScenarioBundleStore newCachedLenientScenarioBundleStore(LenientScenarioBundleStore inner, int ttl, Clock clock) {
        return new CachedLenientScenarioBundleStore(
                inner,
                Caches.<LenientScenarioBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientScenarioBundle> findLenientScenarioBundles(LenientScenarioBundleStore store, LenientScenarioBundleQuery query) {
        return query.apply(store.list());
    }
}
