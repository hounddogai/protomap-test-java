package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPeriodCloseAuditStores {
    private CappedPeriodCloseAuditStores() {}

    public static CappedPeriodCloseAuditStore newMemoryCappedPeriodCloseAuditStore() {
        return new MemoryCappedPeriodCloseAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPeriodCloseAuditStore newCachedCappedPeriodCloseAuditStore(CappedPeriodCloseAuditStore inner, int ttl, Clock clock) {
        return new CachedCappedPeriodCloseAuditStore(
                inner,
                Caches.<CappedPeriodCloseAudit>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedPeriodCloseAudit> findCappedPeriodCloseAudits(CappedPeriodCloseAuditStore store, CappedPeriodCloseAuditQuery query) {
        return query.apply(store.list());
    }
}
