package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionAuditStores {
    private ProvisionAuditStores() {}

    public static ProvisionAuditStore newMemoryProvisionAuditStore() {
        return new MemoryProvisionAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionAuditStore newCachedProvisionAuditStore(ProvisionAuditStore inner, int ttl, Clock clock) {
        return new CachedProvisionAuditStore(inner, Caches.<ProvisionAudit>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ProvisionAudit> findProvisionAudits(ProvisionAuditStore store, ProvisionAuditQuery query) {
        return query.apply(store.list());
    }
}
