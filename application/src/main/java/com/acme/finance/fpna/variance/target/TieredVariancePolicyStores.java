package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredVariancePolicyStores {
    private TieredVariancePolicyStores() {}

    public static TieredVariancePolicyStore newMemoryTieredVariancePolicyStore() {
        return new MemoryTieredVariancePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredVariancePolicyStore newCachedTieredVariancePolicyStore(TieredVariancePolicyStore inner, int ttl, Clock clock) {
        return new CachedTieredVariancePolicyStore(
                inner,
                Caches.<TieredVariancePolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredVariancePolicy> findTieredVariancePolicies(TieredVariancePolicyStore store, TieredVariancePolicyQuery query) {
        return query.apply(store.list());
    }
}
