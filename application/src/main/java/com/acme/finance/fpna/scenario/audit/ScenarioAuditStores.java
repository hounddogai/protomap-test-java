package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioAuditStores {
    private ScenarioAuditStores() {}

    public static ScenarioAuditStore newMemoryScenarioAuditStore() {
        return new MemoryScenarioAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioAuditStore newCachedScenarioAuditStore(ScenarioAuditStore inner, int ttl, Clock clock) {
        return new CachedScenarioAuditStore(inner, Caches.<ScenarioAudit>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScenarioAudit> findScenarioAudits(ScenarioAuditStore store, ScenarioAuditQuery query) {
        return query.apply(store.list());
    }
}
