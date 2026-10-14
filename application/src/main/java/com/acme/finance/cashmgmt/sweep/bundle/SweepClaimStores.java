package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepClaimStores {
    private SweepClaimStores() {}

    public static SweepClaimStore newMemorySweepClaimStore() {
        return new MemorySweepClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepClaimStore newCachedSweepClaimStore(SweepClaimStore inner, int ttl, Clock clock) {
        return new CachedSweepClaimStore(inner, Caches.<SweepClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepClaim> findSweepClaims(SweepClaimStore store, SweepClaimQuery query) {
        return query.apply(store.list());
    }
}
