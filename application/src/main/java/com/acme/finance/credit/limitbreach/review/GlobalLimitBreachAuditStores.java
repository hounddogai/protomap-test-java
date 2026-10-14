package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLimitBreachAuditStores {
    private GlobalLimitBreachAuditStores() {}

    public static GlobalLimitBreachAuditStore newMemoryGlobalLimitBreachAuditStore() {
        return new MemoryGlobalLimitBreachAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLimitBreachAuditStore newCachedGlobalLimitBreachAuditStore(GlobalLimitBreachAuditStore inner, int ttl, Clock clock) {
        return new CachedGlobalLimitBreachAuditStore(
                inner,
                Caches.<GlobalLimitBreachAudit>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLimitBreachAudit> findGlobalLimitBreachAudits(GlobalLimitBreachAuditStore store, GlobalLimitBreachAuditQuery query) {
        return query.apply(store.list());
    }
}
