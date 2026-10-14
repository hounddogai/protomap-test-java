package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionClaimStores {
    private DistributionClaimStores() {}

    public static DistributionClaimStore newMemoryDistributionClaimStore() {
        return new MemoryDistributionClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionClaimStore newCachedDistributionClaimStore(DistributionClaimStore inner, int ttl, Clock clock) {
        return new CachedDistributionClaimStore(inner, Caches.<DistributionClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DistributionClaim> findDistributionClaims(DistributionClaimStore store, DistributionClaimQuery query) {
        return query.apply(store.list());
    }
}
