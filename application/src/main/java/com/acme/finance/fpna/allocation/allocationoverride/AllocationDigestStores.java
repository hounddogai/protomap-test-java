package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationDigestStores {
    private AllocationDigestStores() {}

    public static AllocationDigestStore newMemoryAllocationDigestStore() {
        return new MemoryAllocationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationDigestStore newCachedAllocationDigestStore(AllocationDigestStore inner, int ttl, Clock clock) {
        return new CachedAllocationDigestStore(inner, Caches.<AllocationDigest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AllocationDigest> findAllocationDigests(AllocationDigestStore store, AllocationDigestQuery query) {
        return query.apply(store.list());
    }
}
