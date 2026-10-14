package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveFundAuditStores {
    private AdaptiveFundAuditStores() {}

    public static AdaptiveFundAuditStore newMemoryAdaptiveFundAuditStore() {
        return new MemoryAdaptiveFundAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveFundAuditStore newCachedAdaptiveFundAuditStore(AdaptiveFundAuditStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveFundAuditStore(inner, Caches.<AdaptiveFundAudit>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AdaptiveFundAudit> findAdaptiveFundAudits(AdaptiveFundAuditStore store, AdaptiveFundAuditQuery query) {
        return query.apply(store.list());
    }
}
