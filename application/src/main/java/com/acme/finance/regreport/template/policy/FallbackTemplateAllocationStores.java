package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackTemplateAllocationStores {
    private FallbackTemplateAllocationStores() {}

    public static FallbackTemplateAllocationStore newMemoryFallbackTemplateAllocationStore() {
        return new MemoryFallbackTemplateAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackTemplateAllocationStore newCachedFallbackTemplateAllocationStore(FallbackTemplateAllocationStore inner, int ttl, Clock clock) {
        return new CachedFallbackTemplateAllocationStore(
                inner,
                Caches.<FallbackTemplateAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackTemplateAllocation> findFallbackTemplateAllocations(FallbackTemplateAllocationStore store, FallbackTemplateAllocationQuery query) {
        return query.apply(store.list());
    }
}
