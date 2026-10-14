package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioClaimStores {
    private ScenarioClaimStores() {}

    public static ScenarioClaimStore newMemoryScenarioClaimStore() {
        return new MemoryScenarioClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioClaimStore newCachedScenarioClaimStore(ScenarioClaimStore inner, int ttl, Clock clock) {
        return new CachedScenarioClaimStore(inner, Caches.<ScenarioClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioClaim> findScenarioClaims(ScenarioClaimStore store, ScenarioClaimQuery query) {
        return query.apply(store.list());
    }
}
