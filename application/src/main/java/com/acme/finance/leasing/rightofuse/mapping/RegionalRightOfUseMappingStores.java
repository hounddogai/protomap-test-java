package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalRightOfUseMappingStores {
    private RegionalRightOfUseMappingStores() {}

    public static RegionalRightOfUseMappingStore newMemoryRegionalRightOfUseMappingStore() {
        return new MemoryRegionalRightOfUseMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalRightOfUseMappingStore newCachedRegionalRightOfUseMappingStore(RegionalRightOfUseMappingStore inner, int ttl, Clock clock) {
        return new CachedRegionalRightOfUseMappingStore(
                inner,
                Caches.<RegionalRightOfUseMapping>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalRightOfUseMapping> findRegionalRightOfUseMappings(RegionalRightOfUseMappingStore store, RegionalRightOfUseMappingQuery query) {
        return query.apply(store.list());
    }
}
