package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRenewalPolicyStores {
    private FallbackRenewalPolicyStores() {}

    public static FallbackRenewalPolicyStore newMemoryFallbackRenewalPolicyStore() {
        return new MemoryFallbackRenewalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRenewalPolicyStore newCachedFallbackRenewalPolicyStore(FallbackRenewalPolicyStore inner, int ttl, Clock clock) {
        return new CachedFallbackRenewalPolicyStore(
                inner,
                Caches.<FallbackRenewalPolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRenewalPolicy> findFallbackRenewalPolicies(FallbackRenewalPolicyStore store, FallbackRenewalPolicyQuery query) {
        return query.apply(store.list());
    }
}
