package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionRequestStores {
    private DistributionRequestStores() {}

    public static DistributionRequestStore newMemoryDistributionRequestStore() {
        return new MemoryDistributionRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionRequestStore newCachedDistributionRequestStore(DistributionRequestStore inner, int ttl, Clock clock) {
        return new CachedDistributionRequestStore(
                inner,
                Caches.<DistributionRequest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DistributionRequest> findDistributionRequests(DistributionRequestStore store, DistributionRequestQuery query) {
        return query.apply(store.list());
    }
}
