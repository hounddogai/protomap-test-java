package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAllocationMappingStores {
    private LegacyAllocationMappingStores() {}

    public static LegacyAllocationMappingStore newMemoryLegacyAllocationMappingStore() {
        return new MemoryLegacyAllocationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAllocationMappingStore newCachedLegacyAllocationMappingStore(LegacyAllocationMappingStore inner, int ttl, Clock clock) {
        return new CachedLegacyAllocationMappingStore(
                inner,
                Caches.<LegacyAllocationMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAllocationMapping> findLegacyAllocationMappings(LegacyAllocationMappingStore store, LegacyAllocationMappingQuery query) {
        return query.apply(store.list());
    }
}
