package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantAuditStores {
    private CovenantAuditStores() {}

    public static CovenantAuditStore newMemoryCovenantAuditStore() {
        return new MemoryCovenantAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantAuditStore newCachedCovenantAuditStore(CovenantAuditStore inner, int ttl, Clock clock) {
        return new CachedCovenantAuditStore(inner, Caches.<CovenantAudit>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CovenantAudit> findCovenantAudits(CovenantAuditStore store, CovenantAuditQuery query) {
        return query.apply(store.list());
    }
}
