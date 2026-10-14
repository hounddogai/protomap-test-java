package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachAuditStores {
    private PolicyBreachAuditStores() {}

    public static PolicyBreachAuditStore newMemoryPolicyBreachAuditStore() {
        return new MemoryPolicyBreachAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachAuditStore newCachedPolicyBreachAuditStore(PolicyBreachAuditStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachAuditStore(inner, Caches.<PolicyBreachAudit>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachAudit> findPolicyBreachAudits(PolicyBreachAuditStore store, PolicyBreachAuditQuery query) {
        return query.apply(store.list());
    }
}
