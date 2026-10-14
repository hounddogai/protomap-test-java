package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAllocationExceptionStores {
    private LegacyAllocationExceptionStores() {}

    public static LegacyAllocationExceptionStore newMemoryLegacyAllocationExceptionStore() {
        return new MemoryLegacyAllocationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAllocationExceptionStore newCachedLegacyAllocationExceptionStore(LegacyAllocationExceptionStore inner, int ttl, Clock clock) {
        return new CachedLegacyAllocationExceptionStore(
                inner,
                Caches.<LegacyAllocationException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAllocationException> findLegacyAllocationExceptions(LegacyAllocationExceptionStore store, LegacyAllocationExceptionQuery query) {
        return query.apply(store.list());
    }
}
