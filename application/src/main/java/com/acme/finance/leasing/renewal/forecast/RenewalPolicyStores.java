package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalPolicyStores {
    private RenewalPolicyStores() {}

    public static RenewalPolicyStore newMemoryRenewalPolicyStore() {
        return new MemoryRenewalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalPolicyStore newCachedRenewalPolicyStore(RenewalPolicyStore inner, int ttl, Clock clock) {
        return new CachedRenewalPolicyStore(inner, Caches.<RenewalPolicy>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RenewalPolicy> findRenewalPolicies(RenewalPolicyStore store, RenewalPolicyQuery query) {
        return query.apply(store.list());
    }
}
