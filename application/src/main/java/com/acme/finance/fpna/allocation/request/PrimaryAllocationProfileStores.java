package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAllocationProfileStores {
    private PrimaryAllocationProfileStores() {}

    public static PrimaryAllocationProfileStore newMemoryPrimaryAllocationProfileStore() {
        return new MemoryPrimaryAllocationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAllocationProfileStore newCachedPrimaryAllocationProfileStore(PrimaryAllocationProfileStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAllocationProfileStore(
                inner,
                Caches.<PrimaryAllocationProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAllocationProfile> findPrimaryAllocationProfiles(PrimaryAllocationProfileStore store, PrimaryAllocationProfileQuery query) {
        return query.apply(store.list());
    }
}
