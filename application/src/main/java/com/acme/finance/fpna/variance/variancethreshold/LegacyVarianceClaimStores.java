package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyVarianceClaimStores {
    private LegacyVarianceClaimStores() {}

    public static LegacyVarianceClaimStore newMemoryLegacyVarianceClaimStore() {
        return new MemoryLegacyVarianceClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyVarianceClaimStore newCachedLegacyVarianceClaimStore(LegacyVarianceClaimStore inner, int ttl, Clock clock) {
        return new CachedLegacyVarianceClaimStore(
                inner,
                Caches.<LegacyVarianceClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyVarianceClaim> findLegacyVarianceClaims(LegacyVarianceClaimStore store, LegacyVarianceClaimQuery query) {
        return query.apply(store.list());
    }
}
