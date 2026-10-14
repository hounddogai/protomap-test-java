package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCovenantAuditStores {
    private PrimaryCovenantAuditStores() {}

    public static PrimaryCovenantAuditStore newMemoryPrimaryCovenantAuditStore() {
        return new MemoryPrimaryCovenantAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCovenantAuditStore newCachedPrimaryCovenantAuditStore(PrimaryCovenantAuditStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCovenantAuditStore(
                inner,
                Caches.<PrimaryCovenantAudit>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCovenantAudit> findPrimaryCovenantAudits(PrimaryCovenantAuditStore store, PrimaryCovenantAuditQuery query) {
        return query.apply(store.list());
    }
}
