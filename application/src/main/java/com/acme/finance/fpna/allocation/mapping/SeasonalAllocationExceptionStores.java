package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalAllocationExceptionStores {
    private SeasonalAllocationExceptionStores() {}

    public static SeasonalAllocationExceptionStore newMemorySeasonalAllocationExceptionStore() {
        return new MemorySeasonalAllocationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalAllocationExceptionStore newCachedSeasonalAllocationExceptionStore(SeasonalAllocationExceptionStore inner, int ttl, Clock clock) {
        return new CachedSeasonalAllocationExceptionStore(
                inner,
                Caches.<SeasonalAllocationException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalAllocationException> findSeasonalAllocationExceptions(SeasonalAllocationExceptionStore store, SeasonalAllocationExceptionQuery query) {
        return query.apply(store.list());
    }
}
