package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralPolicyStores {
    private CollateralPolicyStores() {}

    public static CollateralPolicyStore newMemoryCollateralPolicyStore() {
        return new MemoryCollateralPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralPolicyStore newCachedCollateralPolicyStore(CollateralPolicyStore inner, int ttl, Clock clock) {
        return new CachedCollateralPolicyStore(inner, Caches.<CollateralPolicy>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CollateralPolicy> findCollateralPolicies(CollateralPolicyStore store, CollateralPolicyQuery query) {
        return query.apply(store.list());
    }
}
