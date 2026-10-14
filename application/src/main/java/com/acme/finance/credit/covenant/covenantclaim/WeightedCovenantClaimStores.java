package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCovenantClaimStores {
    private WeightedCovenantClaimStores() {}

    public static WeightedCovenantClaimStore newMemoryWeightedCovenantClaimStore() {
        return new MemoryWeightedCovenantClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCovenantClaimStore newCachedWeightedCovenantClaimStore(WeightedCovenantClaimStore inner, int ttl, Clock clock) {
        return new CachedWeightedCovenantClaimStore(
                inner,
                Caches.<WeightedCovenantClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCovenantClaim> findWeightedCovenantClaims(WeightedCovenantClaimStore store, WeightedCovenantClaimQuery query) {
        return query.apply(store.list());
    }
}
