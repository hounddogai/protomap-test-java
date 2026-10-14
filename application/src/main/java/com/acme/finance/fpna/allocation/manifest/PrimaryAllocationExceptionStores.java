package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAllocationExceptionStores {
    private PrimaryAllocationExceptionStores() {}

    public static PrimaryAllocationExceptionStore newMemoryPrimaryAllocationExceptionStore() {
        return new MemoryPrimaryAllocationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAllocationExceptionStore newCachedPrimaryAllocationExceptionStore(PrimaryAllocationExceptionStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAllocationExceptionStore(
                inner,
                Caches.<PrimaryAllocationException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAllocationException> findPrimaryAllocationExceptions(PrimaryAllocationExceptionStore store, PrimaryAllocationExceptionQuery query) {
        return query.apply(store.list());
    }
}
