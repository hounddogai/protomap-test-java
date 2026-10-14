package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalScenarioAuditStores {
    private RegionalScenarioAuditStores() {}

    public static RegionalScenarioAuditStore newMemoryRegionalScenarioAuditStore() {
        return new MemoryRegionalScenarioAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalScenarioAuditStore newCachedRegionalScenarioAuditStore(RegionalScenarioAuditStore inner, int ttl, Clock clock) {
        return new CachedRegionalScenarioAuditStore(
                inner,
                Caches.<RegionalScenarioAudit>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalScenarioAudit> findRegionalScenarioAudits(RegionalScenarioAuditStore store, RegionalScenarioAuditQuery query) {
        return query.apply(store.list());
    }
}
