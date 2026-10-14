package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPlanVersionDigestStores {
    private PrimaryPlanVersionDigestStores() {}

    public static PrimaryPlanVersionDigestStore newMemoryPrimaryPlanVersionDigestStore() {
        return new MemoryPrimaryPlanVersionDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPlanVersionDigestStore newCachedPrimaryPlanVersionDigestStore(PrimaryPlanVersionDigestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPlanVersionDigestStore(
                inner,
                Caches.<PrimaryPlanVersionDigest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPlanVersionDigest> findPrimaryPlanVersionDigests(PrimaryPlanVersionDigestStore store, PrimaryPlanVersionDigestQuery query) {
        return query.apply(store.list());
    }
}
