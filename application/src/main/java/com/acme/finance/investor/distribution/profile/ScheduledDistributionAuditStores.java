package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledDistributionAuditStores {
    private ScheduledDistributionAuditStores() {}

    public static ScheduledDistributionAuditStore newMemoryScheduledDistributionAuditStore() {
        return new MemoryScheduledDistributionAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledDistributionAuditStore newCachedScheduledDistributionAuditStore(ScheduledDistributionAuditStore inner, int ttl, Clock clock) {
        return new CachedScheduledDistributionAuditStore(
                inner,
                Caches.<ScheduledDistributionAudit>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledDistributionAudit> findScheduledDistributionAudits(ScheduledDistributionAuditStore store, ScheduledDistributionAuditQuery query) {
        return query.apply(store.list());
    }
}
