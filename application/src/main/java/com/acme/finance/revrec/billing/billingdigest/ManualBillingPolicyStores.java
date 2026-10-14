package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualBillingPolicyStores {
    private ManualBillingPolicyStores() {}

    public static ManualBillingPolicyStore newMemoryManualBillingPolicyStore() {
        return new MemoryManualBillingPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualBillingPolicyStore newCachedManualBillingPolicyStore(ManualBillingPolicyStore inner, int ttl, Clock clock) {
        return new CachedManualBillingPolicyStore(
                inner,
                Caches.<ManualBillingPolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualBillingPolicy> findManualBillingPolicies(ManualBillingPolicyStore store, ManualBillingPolicyQuery query) {
        return query.apply(store.list());
    }
}
