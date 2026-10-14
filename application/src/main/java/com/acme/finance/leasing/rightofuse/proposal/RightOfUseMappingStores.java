package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseMappingStores {
    private RightOfUseMappingStores() {}

    public static RightOfUseMappingStore newMemoryRightOfUseMappingStore() {
        return new MemoryRightOfUseMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseMappingStore newCachedRightOfUseMappingStore(RightOfUseMappingStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseMappingStore(inner, Caches.<RightOfUseMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseMapping> findRightOfUseMappings(RightOfUseMappingStore store, RightOfUseMappingQuery query) {
        return query.apply(store.list());
    }
}
