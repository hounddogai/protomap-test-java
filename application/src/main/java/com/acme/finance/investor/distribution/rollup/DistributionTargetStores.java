package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionTargetStores {
    private DistributionTargetStores() {}

    public static DistributionTargetStore newMemoryDistributionTargetStore() {
        return new MemoryDistributionTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionTargetStore newCachedDistributionTargetStore(DistributionTargetStore inner, int ttl, Clock clock) {
        return new CachedDistributionTargetStore(inner, Caches.<DistributionTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DistributionTarget> findDistributionTargets(DistributionTargetStore store, DistributionTargetQuery query) {
        return query.apply(store.list());
    }
}
