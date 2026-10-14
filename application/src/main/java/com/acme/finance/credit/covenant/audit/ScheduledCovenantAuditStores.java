package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCovenantAuditStores {
    private ScheduledCovenantAuditStores() {}

    public static ScheduledCovenantAuditStore newMemoryScheduledCovenantAuditStore() {
        return new MemoryScheduledCovenantAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCovenantAuditStore newCachedScheduledCovenantAuditStore(ScheduledCovenantAuditStore inner, int ttl, Clock clock) {
        return new CachedScheduledCovenantAuditStore(
                inner,
                Caches.<ScheduledCovenantAudit>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCovenantAudit> findScheduledCovenantAudits(ScheduledCovenantAuditStore store, ScheduledCovenantAuditQuery query) {
        return query.apply(store.list());
    }
}
