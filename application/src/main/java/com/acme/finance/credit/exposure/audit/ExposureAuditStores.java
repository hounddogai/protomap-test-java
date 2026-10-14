package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureAuditStores {
    private ExposureAuditStores() {}

    public static ExposureAuditStore newMemoryExposureAuditStore() {
        return new MemoryExposureAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureAuditStore newCachedExposureAuditStore(ExposureAuditStore inner, int ttl, Clock clock) {
        return new CachedExposureAuditStore(inner, Caches.<ExposureAudit>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ExposureAudit> findExposureAudits(ExposureAuditStore store, ExposureAuditQuery query) {
        return query.apply(store.list());
    }
}
