package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusAuditStores {
    private NexusAuditStores() {}

    public static NexusAuditStore newMemoryNexusAuditStore() {
        return new MemoryNexusAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusAuditStore newCachedNexusAuditStore(NexusAuditStore inner, int ttl, Clock clock) {
        return new CachedNexusAuditStore(inner, Caches.<NexusAudit>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<NexusAudit> findNexusAudits(NexusAuditStore store, NexusAuditQuery query) {
        return query.apply(store.list());
    }
}
