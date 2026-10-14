package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceClaimStores {
    private VarianceClaimStores() {}

    public static VarianceClaimStore newMemoryVarianceClaimStore() {
        return new MemoryVarianceClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceClaimStore newCachedVarianceClaimStore(VarianceClaimStore inner, int ttl, Clock clock) {
        return new CachedVarianceClaimStore(inner, Caches.<VarianceClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VarianceClaim> findVarianceClaims(VarianceClaimStore store, VarianceClaimQuery query) {
        return query.apply(store.list());
    }
}
