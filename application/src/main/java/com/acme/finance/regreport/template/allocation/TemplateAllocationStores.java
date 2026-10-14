package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateAllocationStores {
    private TemplateAllocationStores() {}

    public static TemplateAllocationStore newMemoryTemplateAllocationStore() {
        return new MemoryTemplateAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateAllocationStore newCachedTemplateAllocationStore(TemplateAllocationStore inner, int ttl, Clock clock) {
        return new CachedTemplateAllocationStore(inner, Caches.<TemplateAllocation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateAllocation> findTemplateAllocations(TemplateAllocationStore store, TemplateAllocationQuery query) {
        return query.apply(store.list());
    }
}
