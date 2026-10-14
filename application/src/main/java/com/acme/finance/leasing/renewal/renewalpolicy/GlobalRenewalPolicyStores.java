package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalRenewalPolicyStores {
    private GlobalRenewalPolicyStores() {}

    public static GlobalRenewalPolicyStore newMemoryGlobalRenewalPolicyStore() {
        return new MemoryGlobalRenewalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalRenewalPolicyStore newCachedGlobalRenewalPolicyStore(GlobalRenewalPolicyStore inner, int ttl, Clock clock) {
        return new CachedGlobalRenewalPolicyStore(
                inner,
                Caches.<GlobalRenewalPolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalRenewalPolicy> findGlobalRenewalPolicies(GlobalRenewalPolicyStore store, GlobalRenewalPolicyQuery query) {
        return query.apply(store.list());
    }
}
