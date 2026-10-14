package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionMappingStores {
    private DistributionMappingStores() {}

    public static DistributionMappingStore newMemoryDistributionMappingStore() {
        return new MemoryDistributionMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionMappingStore newCachedDistributionMappingStore(DistributionMappingStore inner, int ttl, Clock clock) {
        return new CachedDistributionMappingStore(
                inner,
                Caches.<DistributionMapping>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DistributionMapping> findDistributionMappings(DistributionMappingStore store, DistributionMappingQuery query) {
        return query.apply(store.list());
    }
}
