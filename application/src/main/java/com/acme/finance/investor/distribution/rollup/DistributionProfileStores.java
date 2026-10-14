package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionProfileStores {
    private DistributionProfileStores() {}

    public static DistributionProfileStore newMemoryDistributionProfileStore() {
        return new MemoryDistributionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionProfileStore newCachedDistributionProfileStore(DistributionProfileStore inner, int ttl, Clock clock) {
        return new CachedDistributionProfileStore(inner, Caches.<DistributionProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DistributionProfile> findDistributionProfiles(DistributionProfileStore store, DistributionProfileQuery query) {
        return query.apply(store.list());
    }
}
