package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioAssignmentStores {
    private ScenarioAssignmentStores() {}

    public static ScenarioAssignmentStore newMemoryScenarioAssignmentStore() {
        return new MemoryScenarioAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioAssignmentStore newCachedScenarioAssignmentStore(ScenarioAssignmentStore inner, int ttl, Clock clock) {
        return new CachedScenarioAssignmentStore(inner, Caches.<ScenarioAssignment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioAssignment> findScenarioAssignments(ScenarioAssignmentStore store, ScenarioAssignmentQuery query) {
        return query.apply(store.list());
    }
}
