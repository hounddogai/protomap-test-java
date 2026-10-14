package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanMappingStores {
    private HeadcountPlanMappingStores() {}

    public static HeadcountPlanMappingStore newMemoryHeadcountPlanMappingStore() {
        return new MemoryHeadcountPlanMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanMappingStore newCachedHeadcountPlanMappingStore(HeadcountPlanMappingStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanMappingStore(
                inner,
                Caches.<HeadcountPlanMapping>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanMapping> findHeadcountPlanMappings(HeadcountPlanMappingStore store, HeadcountPlanMappingQuery query) {
        return query.apply(store.list());
    }
}
