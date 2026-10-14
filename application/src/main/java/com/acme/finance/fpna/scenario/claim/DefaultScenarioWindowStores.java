package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultScenarioWindowStores {
    private DefaultScenarioWindowStores() {}

    public static DefaultScenarioWindowStore newMemoryDefaultScenarioWindowStore() {
        return new MemoryDefaultScenarioWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultScenarioWindowStore newCachedDefaultScenarioWindowStore(DefaultScenarioWindowStore inner, int ttl, Clock clock) {
        return new CachedDefaultScenarioWindowStore(
                inner,
                Caches.<DefaultScenarioWindow>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultScenarioWindow> findDefaultScenarioWindows(DefaultScenarioWindowStore store, DefaultScenarioWindowQuery query) {
        return query.apply(store.list());
    }
}
