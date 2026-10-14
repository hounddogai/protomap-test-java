package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyScenarioRequestStores {
    private LegacyScenarioRequestStores() {}

    public static LegacyScenarioRequestStore newMemoryLegacyScenarioRequestStore() {
        return new MemoryLegacyScenarioRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyScenarioRequestStore newCachedLegacyScenarioRequestStore(LegacyScenarioRequestStore inner, int ttl, Clock clock) {
        return new CachedLegacyScenarioRequestStore(
                inner,
                Caches.<LegacyScenarioRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyScenarioRequest> findLegacyScenarioRequests(LegacyScenarioRequestStore store, LegacyScenarioRequestQuery query) {
        return query.apply(store.list());
    }
}
