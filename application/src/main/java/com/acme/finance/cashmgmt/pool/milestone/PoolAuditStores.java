package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolAuditStores {
    private PoolAuditStores() {}

    public static PoolAuditStore newMemoryPoolAuditStore() {
        return new MemoryPoolAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolAuditStore newCachedPoolAuditStore(PoolAuditStore inner, int ttl, Clock clock) {
        return new CachedPoolAuditStore(inner, Caches.<PoolAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolAudit> findPoolAudits(PoolAuditStore store, PoolAuditQuery query) {
        return query.apply(store.list());
    }
}
