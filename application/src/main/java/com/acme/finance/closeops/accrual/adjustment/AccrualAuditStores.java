package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualAuditStores {
    private AccrualAuditStores() {}

    public static AccrualAuditStore newMemoryAccrualAuditStore() {
        return new MemoryAccrualAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualAuditStore newCachedAccrualAuditStore(AccrualAuditStore inner, int ttl, Clock clock) {
        return new CachedAccrualAuditStore(inner, Caches.<AccrualAudit>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AccrualAudit> findAccrualAudits(AccrualAuditStore store, AccrualAuditQuery query) {
        return query.apply(store.list());
    }
}
