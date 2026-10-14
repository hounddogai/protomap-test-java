package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanAuditStores {
    private HeadcountPlanAuditStores() {}

    public static HeadcountPlanAuditStore newMemoryHeadcountPlanAuditStore() {
        return new MemoryHeadcountPlanAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanAuditStore newCachedHeadcountPlanAuditStore(HeadcountPlanAuditStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanAuditStore(inner, Caches.<HeadcountPlanAudit>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanAudit> findHeadcountPlanAudits(HeadcountPlanAuditStore store, HeadcountPlanAuditQuery query) {
        return query.apply(store.list());
    }
}
