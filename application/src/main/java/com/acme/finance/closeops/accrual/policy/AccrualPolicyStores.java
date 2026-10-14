package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualPolicyStores {
    private AccrualPolicyStores() {}

    public static AccrualPolicyStore newMemoryAccrualPolicyStore() {
        return new MemoryAccrualPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualPolicyStore newCachedAccrualPolicyStore(AccrualPolicyStore inner, int ttl, Clock clock) {
        return new CachedAccrualPolicyStore(inner, Caches.<AccrualPolicy>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualPolicy> findAccrualPolicies(AccrualPolicyStore store, AccrualPolicyQuery query) {
        return query.apply(store.list());
    }
}
