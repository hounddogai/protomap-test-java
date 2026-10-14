package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionAuditStores {
    private DistributionAuditStores() {}

    public static DistributionAuditStore newMemoryDistributionAuditStore() {
        return new MemoryDistributionAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionAuditStore newCachedDistributionAuditStore(DistributionAuditStore inner, int ttl, Clock clock) {
        return new CachedDistributionAuditStore(inner, Caches.<DistributionAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DistributionAudit> findDistributionAudits(DistributionAuditStore store, DistributionAuditQuery query) {
        return query.apply(store.list());
    }
}
