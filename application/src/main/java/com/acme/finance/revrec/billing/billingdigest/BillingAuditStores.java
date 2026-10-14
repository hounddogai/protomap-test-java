package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingAuditStores {
    private BillingAuditStores() {}

    public static BillingAuditStore newMemoryBillingAuditStore() {
        return new MemoryBillingAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingAuditStore newCachedBillingAuditStore(BillingAuditStore inner, int ttl, Clock clock) {
        return new CachedBillingAuditStore(inner, Caches.<BillingAudit>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingAudit> findBillingAudits(BillingAuditStore store, BillingAuditQuery query) {
        return query.apply(store.list());
    }
}
