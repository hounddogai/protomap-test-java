package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioSnapshotStores {
    private ScenarioSnapshotStores() {}

    public static ScenarioSnapshotStore newMemoryScenarioSnapshotStore() {
        return new MemoryScenarioSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioSnapshotStore newCachedScenarioSnapshotStore(ScenarioSnapshotStore inner, int ttl, Clock clock) {
        return new CachedScenarioSnapshotStore(inner, Caches.<ScenarioSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioSnapshot> findScenarioSnapshots(ScenarioSnapshotStore store, ScenarioSnapshotQuery query) {
        return query.apply(store.list());
    }
}
