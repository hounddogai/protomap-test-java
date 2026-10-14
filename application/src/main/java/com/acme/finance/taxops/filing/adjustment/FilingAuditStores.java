package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingAuditStores {
    private FilingAuditStores() {}

    public static FilingAuditStore newMemoryFilingAuditStore() {
        return new MemoryFilingAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingAuditStore newCachedFilingAuditStore(FilingAuditStore inner, int ttl, Clock clock) {
        return new CachedFilingAuditStore(inner, Caches.<FilingAudit>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FilingAudit> findFilingAudits(FilingAuditStore store, FilingAuditQuery query) {
        return query.apply(store.list());
    }
}
