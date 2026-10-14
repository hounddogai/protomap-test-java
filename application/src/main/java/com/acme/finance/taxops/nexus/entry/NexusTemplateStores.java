package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusTemplateStores {
    private NexusTemplateStores() {}

    public static NexusTemplateStore newMemoryNexusTemplateStore() {
        return new MemoryNexusTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusTemplateStore newCachedNexusTemplateStore(NexusTemplateStore inner, int ttl, Clock clock) {
        return new CachedNexusTemplateStore(inner, Caches.<NexusTemplate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NexusTemplate> findNexusTemplates(NexusTemplateStore store, NexusTemplateQuery query) {
        return query.apply(store.list());
    }
}
