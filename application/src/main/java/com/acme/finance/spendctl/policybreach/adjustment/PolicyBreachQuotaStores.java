package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachQuotaStores {
    private PolicyBreachQuotaStores() {}

    public static PolicyBreachQuotaStore newMemoryPolicyBreachQuotaStore() {
        return new MemoryPolicyBreachQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachQuotaStore newCachedPolicyBreachQuotaStore(PolicyBreachQuotaStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachQuotaStore(inner, Caches.<PolicyBreachQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachQuota> findPolicyBreachQuotas(PolicyBreachQuotaStore store, PolicyBreachQuotaQuery query) {
        return query.apply(store.list());
    }
}
