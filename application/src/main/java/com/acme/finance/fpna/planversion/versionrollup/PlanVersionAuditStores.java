package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionAuditStores {
    private PlanVersionAuditStores() {}

    public static PlanVersionAuditStore newMemoryPlanVersionAuditStore() {
        return new MemoryPlanVersionAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionAuditStore newCachedPlanVersionAuditStore(PlanVersionAuditStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionAuditStore(inner, Caches.<PlanVersionAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PlanVersionAudit> findPlanVersionAudits(PlanVersionAuditStore store, PlanVersionAuditQuery query) {
        return query.apply(store.list());
    }
}
