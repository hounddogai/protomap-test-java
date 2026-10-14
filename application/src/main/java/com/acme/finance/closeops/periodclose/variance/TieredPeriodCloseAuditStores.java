package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPeriodCloseAuditStores {
    private TieredPeriodCloseAuditStores() {}

    public static TieredPeriodCloseAuditStore newMemoryTieredPeriodCloseAuditStore() {
        return new MemoryTieredPeriodCloseAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPeriodCloseAuditStore newCachedTieredPeriodCloseAuditStore(TieredPeriodCloseAuditStore inner, int ttl, Clock clock) {
        return new CachedTieredPeriodCloseAuditStore(
                inner,
                Caches.<TieredPeriodCloseAudit>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredPeriodCloseAudit> findTieredPeriodCloseAudits(TieredPeriodCloseAuditStore store, TieredPeriodCloseAuditQuery query) {
        return query.apply(store.list());
    }
}
