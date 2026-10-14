package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingPolicyStores {
    private WithholdingPolicyStores() {}

    public static WithholdingPolicyStore newMemoryWithholdingPolicyStore() {
        return new MemoryWithholdingPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingPolicyStore newCachedWithholdingPolicyStore(WithholdingPolicyStore inner, int ttl, Clock clock) {
        return new CachedWithholdingPolicyStore(inner, Caches.<WithholdingPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<WithholdingPolicy> findWithholdingPolicies(WithholdingPolicyStore store, WithholdingPolicyQuery query) {
        return query.apply(store.list());
    }
}
