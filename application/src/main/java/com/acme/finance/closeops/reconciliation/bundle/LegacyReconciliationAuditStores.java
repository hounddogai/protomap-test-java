package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyReconciliationAuditStores {
    private LegacyReconciliationAuditStores() {}

    public static LegacyReconciliationAuditStore newMemoryLegacyReconciliationAuditStore() {
        return new MemoryLegacyReconciliationAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyReconciliationAuditStore newCachedLegacyReconciliationAuditStore(LegacyReconciliationAuditStore inner, int ttl, Clock clock) {
        return new CachedLegacyReconciliationAuditStore(
                inner,
                Caches.<LegacyReconciliationAudit>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyReconciliationAudit> findLegacyReconciliationAudits(LegacyReconciliationAuditStore store, LegacyReconciliationAuditQuery query) {
        return query.apply(store.list());
    }
}
