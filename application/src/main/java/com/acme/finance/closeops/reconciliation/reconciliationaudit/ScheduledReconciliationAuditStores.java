package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledReconciliationAuditStores {
    private ScheduledReconciliationAuditStores() {}

    public static ScheduledReconciliationAuditStore newMemoryScheduledReconciliationAuditStore() {
        return new MemoryScheduledReconciliationAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledReconciliationAuditStore newCachedScheduledReconciliationAuditStore(ScheduledReconciliationAuditStore inner, int ttl, Clock clock) {
        return new CachedScheduledReconciliationAuditStore(
                inner,
                Caches.<ScheduledReconciliationAudit>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledReconciliationAudit> findScheduledReconciliationAudits(ScheduledReconciliationAuditStore store, ScheduledReconciliationAuditQuery query) {
        return query.apply(store.list());
    }
}
