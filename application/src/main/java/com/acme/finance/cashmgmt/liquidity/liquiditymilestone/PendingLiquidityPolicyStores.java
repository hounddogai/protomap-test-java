package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingLiquidityPolicyStores {
    private PendingLiquidityPolicyStores() {}

    public static PendingLiquidityPolicyStore newMemoryPendingLiquidityPolicyStore() {
        return new MemoryPendingLiquidityPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingLiquidityPolicyStore newCachedPendingLiquidityPolicyStore(PendingLiquidityPolicyStore inner, int ttl, Clock clock) {
        return new CachedPendingLiquidityPolicyStore(
                inner,
                Caches.<PendingLiquidityPolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingLiquidityPolicy> findPendingLiquidityPolicies(PendingLiquidityPolicyStore store, PendingLiquidityPolicyQuery query) {
        return query.apply(store.list());
    }
}
