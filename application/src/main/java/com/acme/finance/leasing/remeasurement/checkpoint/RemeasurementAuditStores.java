package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementAuditStores {
    private RemeasurementAuditStores() {}

    public static RemeasurementAuditStore newMemoryRemeasurementAuditStore() {
        return new MemoryRemeasurementAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementAuditStore newCachedRemeasurementAuditStore(RemeasurementAuditStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementAuditStore(inner, Caches.<RemeasurementAudit>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RemeasurementAudit> findRemeasurementAudits(RemeasurementAuditStore store, RemeasurementAuditQuery query) {
        return query.apply(store.list());
    }
}
