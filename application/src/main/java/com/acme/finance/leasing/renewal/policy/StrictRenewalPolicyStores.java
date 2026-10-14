package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictRenewalPolicyStores {
    private StrictRenewalPolicyStores() {}

    public static StrictRenewalPolicyStore newMemoryStrictRenewalPolicyStore() {
        return new MemoryStrictRenewalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictRenewalPolicyStore newCachedStrictRenewalPolicyStore(StrictRenewalPolicyStore inner, int ttl, Clock clock) {
        return new CachedStrictRenewalPolicyStore(
                inner,
                Caches.<StrictRenewalPolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictRenewalPolicy> findStrictRenewalPolicies(StrictRenewalPolicyStore store, StrictRenewalPolicyQuery query) {
        return query.apply(store.list());
    }
}
